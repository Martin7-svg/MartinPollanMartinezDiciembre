import java.util.Scanner;
import java.util.Random
public class Ejercicio1examenDiciembre {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random ranndom = new Random();
        int cantidad;
        //1.Pedir y validar la cantidad
        do {
            System.out.print("¿Cuántos números quieres generar? ");
            cantidad = sc.nextInt();
        } while (cantidad < 5 || cantidad > 15);
        //2.


    }
}
