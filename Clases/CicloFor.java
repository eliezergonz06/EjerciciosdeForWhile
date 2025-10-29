package Clases;

import java.util.Scanner;

public class CicloFor {
    Scanner sc = new Scanner(System.in);

    public void forHechizo() {
        System.out.println("\n=== EJERCICIOS CON CICLO FOR ===");
        System.out.println("1. Imprimir numeros del 1 al 10");
        System.out.println("2. Tabla de multiplicar");
        System.out.println("3. Suma del 1 al 100");
        System.out.println("4. Numeros pares del 2 al 20");
        System.out.println("5. Calcular factorial");
        System.out.print("Seleccione un ejercicio (1-5): ");
        int opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                // Imprimir numeros del 1 al 10
                for (int i = 1; i <= 10; i++) {
                    System.out.println(i);
                }
                break;

            case 2:
                // Tabla de multiplicar
                System.out.print("Ingrese un numero: ");
                int num = sc.nextInt();
                for (int i = 1; i <= 10; i++) {
                    System.out.println(num + " x " + i + " = " + (num * i));
                }
                break;

            case 3:
                // Sumar del 1 al 100
                int suma = 0;
                for (int i = 1; i <= 100; i++) {
                    suma += i;
                }
                System.out.println("La suma de 1 a 100 es: " + suma);
                break;

            case 4:
                // Numeros pares del 2 al 20
                for (int i = 2; i <= 20; i += 2) {
                    System.out.println(i);
                }
                break;

            case 5:
                // Factorial
                System.out.print("Ingrese un numero: ");
                int n = sc.nextInt();
                int factorial = 1;
                for (int i = 1; i <= n; i++) {
                    factorial *= i;
                }
                System.out.println("El factorial de " + n + " es: " + factorial);
                break;

            default:
                System.out.println(" Opcion invalida");
        }
    }
}
