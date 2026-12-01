import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;

public class Servidor {

    public Random n_random;
    public int numero;
    public Socket socket;

    public Servidor(Random n_random) {
        this.n_random = n_random;
    }

    public void num() {
        try (ServerSocket dt = new ServerSocket(6666)) {
            while (true) {
                Socket socket = dt.accept();
                BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

                numero = n_random.nextInt(100) + 1;
                int cuenta = 0;

                while (true) {
                    String texto = entrada.readLine();

                    if (texto == null) {
                        break;
                    }

                    if (texto.trim().equalsIgnoreCase("ADIOS")) {
                        String despedida = "OK Hasta luego";
                        System.out.println(despedida);
                        salida.println(despedida);
                        break;
                    }

                    int adivinar = 0;
                    try {
                        adivinar = Integer.parseInt(texto.trim());
                    } catch (NumberFormatException e) {
                        String error = "ERR Comando no válido";
                        System.out.println(error);
                        salida.println(error);
                        continue;
                    }

                    if (adivinar < 1 || adivinar > 100) {
                        String error = "ERR Comando no válido";
                        System.out.println(error);
                        salida.println(error);
                        continue;
                    }

                    String mensaje = "";

                    if (adivinar > numero) {
                        cuenta++;
                        mensaje = "MENOR";
                    } else if (adivinar < numero) {
                        cuenta++;
                        mensaje = "MAYOR";
                    } else if (adivinar == numero) {
                        cuenta++;
                        mensaje = "ACIERTO en " + cuenta + " intentos";
                    }

                    System.out.println(mensaje);
                    salida.println(mensaje);

                    if (adivinar == numero) {
                        break;
                    }
                }

                socket.close();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }


    public static void main(String[] args) {
        Servidor s = new Servidor(new Random());
        s.num();
    }

}
