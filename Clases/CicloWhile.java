package Clases;

import java.util.Scanner;

public class CicloWhile {
    Scanner sc = new Scanner(System.in);

    public void whileHechizo() {
        System.out.println("\n=== EJERCICIOS CON CICLO WHILE ===");
        System.out.println("1. Imprimir numeros del 1 al 10");
        System.out.println("2. Sumar hasta superar 100");
        System.out.println("3. Numeros impares hasta 15");
        System.out.println("4. Contar regresivamente del 10 al 1");
        System.out.println("5. Producto acumulado hasta N");
        System.out.print("Seleccione un ejercicio (1-5): ");
        int opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                // Imprimir numeros del 1 al 10
                int i = 1;
                while (i <= 10) {
                    System.out.println(i);
                    i++;
                }
                break;

            case 2:
                // Sumar hasta superar 100
                int suma = 0;
                i = 1;
                while (suma <= 100) {
                    suma += i;
                    i++;
                }
                System.out.println("La suma total fue: " + suma);
                break;

            case 3:
                // Números impares hasta 15
                i = 1;
                while (i <= 15) {
                    System.out.println(i);
                    i += 2;
                }
                break;

            case 4:
                // Contar regresivamente del 10 al 1
                i = 10;
                while (i >= 1) {
                    System.out.println(i);
                    i--;
                }
                break;

            case 5:
                // Producto acumulado hasta N
                System.out.print("Ingrese un numero: ");
                int n = sc.nextInt();
                i = 1;
                int producto = 1;
                while (i <= n) {
                    producto *= i;
                    i++;
                }
                System.out.println("El producto acumulado hasta " + n + " es: " + producto);
                break;

            default:
                System.out.println(" Opcion invalida");
        }
    }
}
