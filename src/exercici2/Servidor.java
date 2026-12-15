package exercici2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class Servidor {

    public static void main(String[] args) {

        final int PORT = 2222;

        try (ServerSocket servidor = new ServerSocket(PORT)) {

            IO.println("Servidor TCP escoltant al port " + PORT + "...");

            try (Socket clientSocket = servidor.accept();
                 BufferedReader entrada = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                 PrintWriter sortida = new PrintWriter(clientSocket.getOutputStream(), true)) {

                IO.println("Client connectat des de " + clientSocket.getInetAddress());

                Random random = new Random();
                int secret = random.nextInt(101);

                int numero;
                int intents = 0;

                String missatge;

                while ((missatge = entrada.readLine()) != null) {

                    numero = Integer.parseInt(missatge);
                    intents++;

                    if (numero < secret) {
                        sortida.println("MAJOR");
                    } else if (numero > secret) {
                        sortida.println("MENOR");
                    } else {
                        sortida.println("ENCERTAT! Total d'intents: " + intents);
                        break;
                    }

                }

            }

        } catch (IOException e) {
            IO.println("Error a la xarxa: " + e.getMessage());
        }

    }
}