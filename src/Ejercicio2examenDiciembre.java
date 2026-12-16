import java.util.Scanner;
public class Ejercicio2examenDiciembre {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String frase;
        //1.Pedir una frase de al menos 10 caracteres
        do {
            System.out.print("Introduces una frase:");
            frase = sc.nextLine();
        } while (frase.length() < 10);
        //2.Mostrar en mayusculas
        System.out.println("Mayusculas:" + frase);
        //3.Contar vocales
        int vocales = 0;
        for (int i = 0; i < frase.length(); i++) {
            char letra = frase.charAt(i);
            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
                vocales++;
            }
        }
        System.out.println("Vocales: " + vocales);
        // 4. Contar espacios
        int espacios = 0;
        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == ' ') {
                espacios++;
            }
        }
        System.out.println("Espacios: " + espacios);
        //6.Buscar una letra
        System.out.print("Letra que deseas buscar:");
        String letraBuscada = sc.nextLine();
        int apariciones = 0;
        if (letraBuscada.length() == 0) {
            for (int i = 0; i < letraBuscada.length(); i++) {
                if (frase.charAt(i) == letraBuscada.charAt(i)) {
                    apariciones++;
                }
            }
        }
        System.out.println("Apariciones: " + apariciones);
    }
}
