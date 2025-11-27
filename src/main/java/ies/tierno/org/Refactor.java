package ies.tierno.org;

import java.util.Scanner;

public class Refactor {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            showMenu();
            opcion = scanner.nextInt();
            scanner.nextLine();

            if (opcion == 1) {
                ejecutarSumatorio();
            } else if (opcion == 2) {
                ejecutarMedia();
            } else if (opcion == 3) {
                System.out.println("Saliendo...");
            } else {
                System.out.println("Opción no válida");
            }

        } while (opcion != 3);

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("Selecciona una opción:");
        System.out.println("1. Calcular sumatorio");
        System.out.println("2. Calcular media");
        System.out.println("3. Salir");
    }

    private static void ejecutarSumatorio() {
        int numero = pedirEnteroPositivo("Introdue un entero positivo: ");
        int resultado = sumarHasta(numero);
        System.out.println("El sumatorio es: " + resultado);
    }

    private static void ejecutarMedia() {
        int cantidad = pedirEnteroPositivo("Introduce la cantidad de números: ");
        int suma = 0;

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Introduce un número: ");
            suma += scanner.nextInt();
            scanner.nextLine();
        }

        double media = (double) suma / cantidad;
        System.out.println("La media es: " + media);
    }

    private static int pedirEnteroPositivo(String mensaje) {
        int numero;
        do {
            System.out.print(mensaje);
            numero = scanner.nextInt();
            scanner.nextLine();
        } while (numero <= 0);

        return numero;
    }

    private static int sumarHasta(int limite) {
        int suma = 0;
        for (int i = 1; i <= limite; i++) {
            suma += i;
        }
        return suma;
    }
}



