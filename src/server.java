import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;
public class server {


    public static  void main(String[] args){
        try{ServerSocket server =new ServerSocket(5555);
            Socket cliente = server.accept();

            BufferedReader paquete = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
            PrintWriter mensage = new PrintWriter(cliente.getOutputStream(),true);


            Random aleatorio = new Random();
            int num = aleatorio.nextInt(100) + 1;
            int intentos = 0;

            while (true) {
                String resultado = paquete.readLine();
            
                if (resultado == null){
                    mensage.println("ERR Comando no válido");
                    break;
                }
                if (resultado.trim().equalsIgnoreCase("ADIOS")) {
                    mensage.println("OK Hasta luego");
                    break;
                }
                intentos++;
                int numero;

                try {
                    numero= Integer.parseInt(resultado.trim());
                } catch (NumberFormatException e) {
                    mensage.println("ERR Comando no válido");
                    continue;
                }

                if(numero < num ){
                    String mayor ="MAYOR";
                    mensage.println(mayor);
                } else if (numero > num) {
                    String menor ="MENOR";
                    mensage.println(menor);
                }else if(numero == num){
                    String fin ="ACIERTO en " + intentos+ " intentos";
                    mensage.println(fin);
                }

            }

            paquete.close();
            mensage.close();
            cliente.close();
            server.close();


        } catch (Exception e) {
            System.out.println("Error de conexión con el cliente: " + e.getMessage());
        }
    }






}
