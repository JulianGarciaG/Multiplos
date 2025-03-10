package org.example;
/**
 * @autor: Julian Andres Garcia Galeano
 * @fecha: 15/10/2024
 * @descripcion: un algoritmo que muestre los múltiplos de 7 para los números de 0 a 1000
 */


public class Main {
    public static void main(String[] args) {
        for (int i = 0; i <= 1000; i++) {
            if (i % 7 == 0) {
                System.out.println(i);
            }
        }
    }
}