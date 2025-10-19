package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. Declarar el array de 10 enteros.
        int[] array = new int[10];
        int n = 0;
        int mediana = 0;
        int maximo = 0;
        int minimo = 0; // Necesitamos variables para almacenar los resultados (datos).
        int pares = 0;
        boolean no_par = false;

        // 2. Crear un objeto Scanner para leer la entrada del usuario.
        Scanner sc = new Scanner(System.in);

        // 3. Rellenar el array con números introducidos por el usuario.
        System.out.println("Dame 10 números enteros:");
        while (n < 10) { // Le pedimos al usuario 10 números para llenar el array.
            // el bucle debe repetirse 10 veces (array de 10 elementos).
            array[n] = sc.nextInt(); // leemos cada numero y lo guardamos en el array.
            n++;
        }
        // Calcular la media, el maximo y minimo, y cuantos son pares e impares.

        for (numero : array) {
            
        }
    }
}