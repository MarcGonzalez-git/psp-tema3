package exercici1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

    public static void main(String[] args) {

        final int PORT = 2222;

        try (ServerSocket servidor = new ServerSocket(PORT)) {

            IO.println("Servidor TCP escoltant al port " + PORT + "...");

            try (Socket clientSokcet = servidor.accept();
                 BufferedReader entrada = new BufferedReader(new InputStreamReader(clientSokcet.getInputStream()));
                 PrintWriter sortida = new PrintWriter(clientSokcet.getOutputStream(), true)) {

                IO.println("Client connectat des de " + clientSokcet.getInetAddress());

                String missatge;
                while ((missatge = entrada.readLine()) != null) {
                    IO.println("Rebut: " + missatge);
                    if ("ADEU".equalsIgnoreCase(missatge)) {
                        sortida.println("Connexió tancada pel servidor.");
                        break;
                    }
                    sortida.println("ECO: " + missatge.toUpperCase());
                }

            }

        } catch (IOException e) {
            IO.println("Error a la xarxa: " + e.getMessage());
        }
    }
}
