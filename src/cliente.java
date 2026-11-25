import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ConnectException;
import java.net.Socket;
import java.util.Scanner;
public class cliente {

    public static void main(String[] args){
        try {
            Socket socket = new Socket("localhost", 5555);

            BufferedReader paquete = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter mensage = new PrintWriter(socket.getOutputStream(), true);


            Scanner teclado = new Scanner(System.in);
            System.out.println("Escribe un numero del 1 al 100");

            while (true) {

                String intento = teclado.nextLine();
                mensage.println(intento);
                String respuesta = paquete.readLine();

                if (respuesta == null) {
                    break;

                }else if (respuesta.equals("OK Hasta luego")) {
                    System.out.println("Servidor: " + respuesta);
                    break;

                }else if (respuesta.equals("MAYOR") || respuesta.equals("MENOR") ){
                    System.out.println("Servidor: "+ respuesta);

                }else{
                    System.out.println("Servidor: "+ respuesta);
                    break;

                }


            }
            paquete.close();
            mensage.close();
            socket.close();
        }catch (ConnectException e){
            System.out.println("server no encontrado");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }



    }
}
