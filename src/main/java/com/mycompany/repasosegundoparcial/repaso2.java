/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.repasosegundoparcial;

import java.io.InputStream;

/**
 *
 * @author FREDY
 */
public class repaso2 {
        static Scanner sc = new Scanner(System.in);

    // Función para la opción 1 (numeral 10 de la imagen)
    static void opcion1() {
        int[] A = {2, 4, 6, 8};
        int[] B = {1, 3, 5, 7};
        int[] C = new int[A.length];

        for (int i = 0; i < A.length; i++) {
            C[i] = A[i] + B[i];
        }

        System.out.println("Resultado vector C (A + B): ");
        for (int c : C) {
            System.out.print(c + " ");
        }
        System.out.println();
    }

    // Función para la opción 2 (numeral 11 de la imagen)
    static void opcion2() {
        int[] A = {5, 10, 15, 20};
        int[] B = {2, 4, 6, 8};
        int[] C = new int[A.length];

        for (int i = 0; i < A.length; i++) {
            C[i] = A[i] - B[i];
        }

        System.out.println("Resultado vector C (A - B): ");
        for (int c : C) {
            System.out.print(c + " ");
        }
        System.out.println();
    }

    // Función para la opción 3 (numeral 12 de la imagen)
    static void opcion3() {
        int[] A = {2, 4, 6};
        int[] B = {3, 5, 7};
        int[] C = new int[A.length];

        for (int i = 0; i < A.length; i++) {
            C[i] = A[i] * B[i];
        }

        System.out.println("Resultado vector C (A * B): ");
        for (int c : C) {
            System.out.print(c + " ");
        }
        System.out.println();
    }

    // Función para la opción 4 (numeral 13 de la imagen)
    static void opcion4() {
        int[] A = {10, 20, 30};
        int[] B = {2, 4, 5};
        int[] C = new int[A.length];

        for (int i = 0; i < A.length; i++) {
            if (B[i] != 0) {
                C[i] = A[i] / B[i];
            } else {
                C[i] = 0;
            }
        }

        System.out.println("Resultado vector C (A / B): ");
        for (int c : C) {
            System.out.print(c + " ");
        }
        System.out.println();
    }

    // Función para la opción 5 (numeral 14 de la imagen)
    static void opcion5() {
        int[] A = {1, 2, 3, 4, 5};
        int suma = 0;
        for (int x : A) {
            suma += x;
        }
        System.out.println("La suma de los elementos del vector A es: " + suma);
    }

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Opción 1 (Numeral 10)");
            System.out.println("2. Opción 2 (Numeral 11)");
            System.out.println("3. Opción 3 (Numeral 12)");
            System.out.println("4. Opción 4 (Numeral 13)");
            System.out.println("5. Opción 5 (Numeral 14)");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> opcion1();
                case 2 -> opcion2();
                case 3 -> opcion3();
                case 4 -> opcion4();
                case 5 -> opcion5();
                case 6 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción inválida, intenta de nuevo.");
            }
        } while (opcion != 6);
    }

    private static class Scanner {

        public Scanner() {
        }

        private Scanner(InputStream in) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private int nextInt() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }
}
    
    

