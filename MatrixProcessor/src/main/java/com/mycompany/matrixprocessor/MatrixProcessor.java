/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.matrixprocessor;

import java.util.Scanner;

public class MatrixProcessor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== MATRIZ A ===");

        System.out.print("Filas de A: ");
        int filasA = sc.nextInt();

        System.out.print("Columnas de A: ");
        int colsA = sc.nextInt();

        System.out.println("\n=== MATRIZ B ===");

        System.out.print("Filas de B: ");
        int filasB = sc.nextInt();

        System.out.print("Columnas de B: ");
        int colsB = sc.nextInt();

        double[][] matrizA = new double[filasA][colsA];
        double[][] matrizB = new double[filasB][colsB];

        System.out.println("\n=== INGRESAR MATRIZ A ===");

        llenarMatriz(sc, matrizA);

        System.out.println("\n=== INGRESAR MATRIZ B ===");

        llenarMatriz(sc, matrizB);

        System.out.println("\nSeleccione operación:");

        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");

        int opcion = sc.nextInt();

        switch (opcion) {

            case 1:

                if (filasA != filasB || colsA != colsB) {

                    System.out.println(
                            "ERROR: Para sumar, las matrices deben tener el mismo tamaño."
                    );

                } else {

                    double[][] suma =
                            sumar(matrizA, matrizB);

                    System.out.println(
                            "\n=== RESULTADO SUMA ==="
                    );

                    imprimir(suma);
                }

                break;

            case 2:

                if (filasA != filasB || colsA != colsB) {

                    System.out.println(
                            "ERROR: Para restar, las matrices deben tener el mismo tamaño."
                    );

                } else {

                    double[][] resta =
                            restar(matrizA, matrizB);

                    System.out.println(
                            "\n=== RESULTADO RESTA ==="
                    );

                    imprimir(resta);
                }

                break;

            case 3:

                if (colsA != filasB) {

                    System.out.println(
                            "ERROR: Las columnas de A deben ser iguales a las filas de B."
                    );

                } else {

                    double[][] mult =
                            multiplicar(matrizA, matrizB);

                    System.out.println(
                            "\n=== RESULTADO MULTIPLICACIÓN ==="
                    );

                    imprimir(mult);
                }

                break;

            default:

                System.out.println("Opción inválida");
        }
    }

    // LLENAR MATRIZ
    public static void llenarMatriz(
            Scanner sc,
            double[][] matriz
    ) {

        for (int i = 0; i < matriz.length; i++) {

            for (int j = 0; j < matriz[i].length; j++) {

                System.out.print(
                        "Elemento [" + i + "][" + j + "]: "
                );

                matriz[i][j] = sc.nextDouble();
            }
        }
    }

    // SUMAR
    public static double[][] sumar(
            double[][] a,
            double[][] b
    ) {

        int filas = a.length;

        int columnas = a[0].length;

        double[][] r =
                new double[filas][columnas];

        for (int i = 0; i < filas; i++) {

            for (int j = 0; j < columnas; j++) {

                r[i][j] = a[i][j] + b[i][j];
            }
        }

        return r;
    }

    // RESTAR
    public static double[][] restar(
            double[][] a,
            double[][] b
    ) {

        int filas = a.length;

        int columnas = a[0].length;

        double[][] r =
                new double[filas][columnas];

        for (int i = 0; i < filas; i++) {

            for (int j = 0; j < columnas; j++) {

                r[i][j] = a[i][j] - b[i][j];
            }
        }

        return r;
    }

    // MULTIPLICAR
    public static double[][] multiplicar(
            double[][] a,
            double[][] b
    ) {

        int filasA = a.length;

        int colsA = a[0].length;

        int colsB = b[0].length;

        double[][] r =
                new double[filasA][colsB];

        for (int i = 0; i < filasA; i++) {

            for (int j = 0; j < colsB; j++) {

                for (int k = 0; k < colsA; k++) {

                    r[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        return r;
    }

    // IMPRIMIR MATRIZ
    public static void imprimir(
            double[][] matriz
    ) {

        for (double[] fila : matriz) {

            System.out.print("[ ");

            for (double valor : fila) {

                System.out.print(valor + "\t");
            }

            System.out.println("]");
        }
    }
}
