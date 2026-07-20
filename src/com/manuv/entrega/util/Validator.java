package com.manuv.entrega.util;

import com.manuv.entrega.exception.InsufficientStockException;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Validator {

    public static void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar un nombre.");
        }
    }

    public static void validatePrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
    }

    public static void validateStock(int stock) {
        if (stock < 0) {
            throw new InsufficientStockException("El stock no puede ser menor a cero.");
        }
    }

    public static void validateCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar una categoria.");
        }
    }

    public static int readInteger(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            try {
                int value = sc.nextInt();
                sc.nextLine(); // limpia el salto de línea pendiente
                return value;
            } catch (InputMismatchException e) {
                System.out.println(" El valor ingresado no es un numero entero. Intente de nuevo.");
                sc.nextLine();
            }
        }
    }

    public static double readDouble(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            try {
                double value = sc.nextDouble();
                sc.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Debe ingresar un número (se puede utilizar coma o punto). Intente de nuevo.");
                sc.nextLine();
            }
        }
    }

    public static String readString(Scanner sc, String message) {
        System.out.print(message);
        return sc.nextLine();
    }
}
