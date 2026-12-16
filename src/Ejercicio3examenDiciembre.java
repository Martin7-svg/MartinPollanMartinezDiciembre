import java.util.Scanner;
public class Ejercicio3examenDiciembre {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //1.Crear los arrays
        String[] productos = {
                "Teclado", "Raton", "Monitor", "Impresora", "Altavoces" };
        double[] precios = {
                25.5, 15.0, 180.0, 95.0, 40.0 };
        //2.Mostrar todos los productos y precios
        System.out.println("LISTADO DE PRODUCTOS");
        for (int i = 0; i < productos.length; i++) {
        }
        //3.Buscar un producto
        System.out.print("\nIntroduce un producto:");
        String buscado = sc.nextLine();
        boolean encontrado = false;
        for (int i = 0; i < productos.length; i++) {
            if (productos[i].equals(buscado)) {
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("El producto no existe");
        }
        //4.Buscar el producto mas caro y sumar precios
        double mayor = precios[0];
        int posicion = 0;
        double sume = 0;
        for (int i = 0; i < productos.length; i++) {
            suma += precios[i];
            if (precios[i] > mayor) {
                mayor = precios[i];
                posicion = i;
            }
        }
        System.out.println("Producto mas caro: " + productos[posicion]);
        System.out.println("Suma de precios:" + )
    }
}
