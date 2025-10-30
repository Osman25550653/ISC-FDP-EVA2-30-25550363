/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva2_triangulo_30;

import java.util.Scanner;

/**
 *
 * @author osman
 */
public class EVA2_TRIANGULO_30 {

    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
        int valor;

        System.out.print("Ingresa un valor: ");
        valor = captu.nextInt();

        // Ciclo para imprimir el patrón
        for (int i = 1; i <= valor; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println(); // Salto de línea
        }

        captu.close();
    }
}

