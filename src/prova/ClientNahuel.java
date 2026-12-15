package prova;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClientNahuel {
    public static void main(String[] args) {
        final String HOST = "192.168.3.40";
        final int PORT = 1500;

        try (Socket socket = new Socket(HOST, PORT);
             BufferedReader entrada = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()));
             PrintWriter sortida = new PrintWriter(
                     socket.getOutputStream(), true);
             Scanner teclat = new Scanner(System.in)) {

            System.out.println("Connectat al servidor. Escriu numeros (ADEU per sortir):");
            String text;
            String resposta;
            do {
                System.out.print("> ");
                text = teclat.nextLine();
                sortida.println(text); // Envia al servidor
                resposta = entrada.readLine(); // Espera resposta
                System.out.println("Servidor respon: " + resposta);
            } while (!resposta.equals("SI!"));

        } catch (IOException e) {
            System.err.println("No s'ha pogut connectar al servidor: " + e.getMessage());
        }
    }
}