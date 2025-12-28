package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int INGRESAR_NOTA = 1;
        final int CANTIDAD_NOTAS = 2;
        int opcion;

        do {
            System.out.println("-------------------------------------");
            System.out.println("===Calculadora de notas===");
            System.out.println("1. Ingresar notas");
            System.out.println("2. ingresar cantidad de notas");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();


            switch (opcion) {
                case INGRESAR_NOTA:
                    ingresarNota(scanner);
                    opcion = 3;
                    break;
                case CANTIDAD_NOTAS:
                    cantidadNota(scanner);
                    opcion = 3;
                    break;
                default:
                    System.out.println("opcioon invalida");
            }
        } while (opcion != 3);
        System.out.println("-------------------------------------");
        scanner.close();
        
    }

    private static void ingresarNota(Scanner scanner) {
        
        Scanner sc = new Scanner(System.in);
        int numeroNotas = 0;
        double nota;
        double totalNotas = 0;
        double notaFinal;

        while (true) {
            System.out.println("===================================");
            System.out.print("Ingresa una nota: ");
            nota = sc.nextDouble();
            totalNotas = totalNotas + nota;
            numeroNotas++;

            int opcion2;
            int opcionSalir = 1;
            do {
                System.out.println("Desea ingresar otra nota?");
                System.out.println("1. Si");
                System.out.println("2. No");
                System.out.print("Digite su respuesta: ");
                opcion2 = sc.nextInt();

                if (opcion2 > 2 || opcion2 < 1) {
                    System.out.println("Opcion invalida.");
                } else if (opcion2 == 1) {
                    opcion2 = 2;
                } else if (opcion2 == 2) {
                    opcion2 = 2;
                    opcionSalir = 0;
                }
            } while (opcion2 != 2);

            if (opcionSalir == 0) {
                notaFinal = totalNotas/numeroNotas;
                System.out.println("===================================");
                System.out.println("La nota final es: " + notaFinal);
                if (notaFinal > 3) {
                    System.out.println("Aprobaste");
                } else {
                    System.out.println("Tu conoces a yaper?");
                }
                break;
            }
        }
    }

    private static void cantidadNota(Scanner scanner) {
        Scanner sc = new Scanner(System.in);
        int cantidadNota = 0;
        double nota = 0;
        double notaFinal;
        double totalNotas = 0;

        System.out.println("===================================");
        System.out.print("Ingresa la cantidad de Notas: ");
        cantidadNota = sc.nextInt();

        for (int i = 1; i <= cantidadNota; i++) {
            System.out.print("Ingresa una nota: ");
            nota = sc.nextDouble();
            totalNotas = totalNotas + nota;
        }

        notaFinal = totalNotas/cantidadNota;
        System.out.println("===================================");
        System.out.println("La nota final es: " + notaFinal);
        if (notaFinal > 3) {
                    System.out.println("Aprobaste");
        } else {
            System.out.println("Tu conoces a yaper?");
        }

    }
}