package exercici7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {
        final String HOST = "127.0.0.1";
        final int PORT = 2222;

        try (Socket socket = new Socket(HOST, PORT);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter sortida = new PrintWriter(socket.getOutputStream(), true);
             Scanner teclat = new Scanner(System.in)) {

            System.out.println("Connectat al servidor. Escriu missatges (ADEU per sortir):");

            int numero;
            String resposta;

            do {

                IO.println("Introdueix un número: ");
                numero = teclat.nextInt();

                sortida.println(numero);

                resposta = entrada.readLine();

                System.out.println("Servidor respon: " + resposta);

            } while (!resposta.startsWith("ENCERTAT"));

        } catch (IOException e) {
            System.err.println("No s'ha pogut connectar al servidor: " + e.getMessage());
        }
    }
}
