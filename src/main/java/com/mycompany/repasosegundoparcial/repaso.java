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
public class repaso {
        // TODO code application logic here
        static Scanner sc = new Scanner(System.in);

    static void incisoA() {
        int[] A = {2, 4, 6, 8};
        int suma = 0;
        for (int x : A) suma += x;
        System.out.println("Suma del vector A: " + suma);
    }

    static void incisoB() {
        int[] A = {5, 10, 15, 20};
        int max = A[0];
        for (int x : A) if (x > max) max = x;
        System.out.println("El valor máximo del vector A es: " + max);
    }

    static void incisoC() {
        int[] A = {2, 4, 6, 8};
        int pares = 0, impares = 0;
        for (int x : A) {
            if (x % 2 == 0) pares++;
            else impares++;
        }
        System.out.println("Cantidad de pares: " + pares);
        System.out.println("Cantidad de impares: " + impares);
    }

    static void incisoD() {
        int[] A = {1, 2, 3, 4, 5};
        System.out.println("Vector en orden inverso:");
        for (int i = A.length - 1; i >= 0; i--) {
            System.out.print(A[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Inciso A");
            System.out.println("2. Inciso B");
            System.out.println("3. Inciso C");
            System.out.println("4. Inciso D");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> incisoA();
                case 2 -> incisoB();
                case 3 -> incisoC();
                case 4 -> incisoD();
                case 5 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción inválida, intenta de nuevo.");
            }
        } while (opcion != 5);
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
    
    

