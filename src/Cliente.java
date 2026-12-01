import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        try (Socket st = new Socket("localhost", 6666);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(st.getInputStream()));
             PrintWriter salida = new PrintWriter(st.getOutputStream(), true);
             Scanner scanner = new Scanner(System.in)) {

            while (true) {
                System.out.println("Dame un número para intentar adivinar: ");
                String intento = scanner.nextLine();

                salida.println(intento);

                String mensaje = entrada.readLine();
                if (mensaje == null) {
                    break;
                }

                System.out.println(mensaje);

                if (mensaje.startsWith("ACIERTO") || mensaje.equals("OK Hasta luego")) {
                    break;
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}