/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculadorabasica;
import java.util.Scanner;

public class CalculadoraBasica {
    static Scanner scanner = new Scanner(System.in);
    static int opcion;
    static double numero1;
    static double numero2;
    static double resultado;

    public static void main(String[] args) {
        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            if (opcion >= 1 && opcion <= 4) {
                System.out.print("Ingrese el primer número: ");
                numero1 = scanner.nextDouble();
                System.out.print("Ingrese el segundo número: ");
                numero2 = scanner.nextDouble();
            }
            switch (opcion) {
                case 1 -> {
                    resultado = sumar(numero1, numero2);
                    System.out.println("El resultado de la suma es: " + resultado);
                }
                case 2 -> {
                    resultado = restar(numero1, numero2);
                    System.out.println("El resultado de la resta es: " + resultado);
                }
                case 3 -> {
                    resultado = multiplicar(numero1, numero2);
                    System.out.println("El resultado de la multiplicación es: " + resultado);
                }
                case 4 -> {
                    if (numero2 != 0) {
                        resultado = dividir(numero1, numero2);
                        System.out.println("El resultado de la división es: " + resultado);
                    } else {
                        System.out.println("Error: No se puede dividir por cero.");
                    }
                }
                case 5 -> System.out.println("Saliendo de la calculadora.");
                default -> System.out.println("Opción no válidao, intente de nuevo.");
            }
            System.out.println("----------------------------------------");
        } while (opcion != 5);
        scanner.close();
    }
    public static void mostrarMenu() {
        System.out.println("--- Menú de Operaciones ---");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
    }
    public static double sumar(double a, double b) {
        return a + b;
    }
    public static double restar(double a, double b) {
        return a - b;
    }
    public static double multiplicar(double a, double b) {
        return a * b;
    }
    public static double dividir(double a, double b) {
        if (b != 0) {
            return a / b;
        } else {
            return 0;
        }
    }
}
