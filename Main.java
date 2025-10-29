
import Clases.CicloFor;
import java.util.Scanner;
import Clases.CicloWhile;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CicloFor forEjercicios = new CicloFor();
        CicloWhile whileEjercicios = new CicloWhile();
        int opcion;

        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Ejercicios con Ciclo FOR");
            System.out.println("2. Ejercicios con Ciclo WHILE");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    forEjercicios.forHechizo();
                    break;

                case 2:
                    whileEjercicios.whileHechizo();
                    break;

                case 0:
                    System.out.println(" Programa finalizado.");
                    break;

                default:
                    System.out.println(" Opcion no valida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}
