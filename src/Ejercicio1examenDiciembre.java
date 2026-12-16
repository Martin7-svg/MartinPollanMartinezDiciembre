import java.util.Scanner;
import java.util.Random;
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
        //2.Crear y rellenar el array
        int[] numeros = new int[cantidad];
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = ranndom.nextInt(100) + 1;
        }
        // 3. Mostrar los números
        System.out.print("Números: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();
        //4.Contar pares e impares
        int pares = 0;
        int impares = 0;
        //5.Mayor, menor y  suma
        int mayor = numeros[0];
        int menor = numeros[0];
        int suma = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
            suma += numeros[i];
        }
        System.out.println("Pares: " + pares);
        System.out.println("Impares: " + impares);
        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);
        //6.Calcular la media
        double media = (double) suma / numeros.length;
        System.out.printf(java.util.Locale.US,
                "Media: %.2f%n", media);
        // 7. Contar números superiores a la media
        int superiores = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > media) {
                superiores++;
            }
        }
        System.out.println("Numeros superiores a la media: " + superiores);
    }
}
