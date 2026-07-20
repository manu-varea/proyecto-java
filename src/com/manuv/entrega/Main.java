package com.manuv.entrega;

import com.manuv.entrega.exception.ProductNotFoundException;
import com.manuv.entrega.exception.InsufficientStockException;
import com.manuv.entrega.model.Product;
import com.manuv.entrega.service.ProductService;
import com.manuv.entrega.ui.Menu;
import com.manuv.entrega.util.Validator;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ProductService service = new ProductService();
        Scanner sc = new Scanner(System.in);
        Menu menu = new Menu(sc, service);

        loadTestData(service);

        int option;

        do {
            menu.showMenu();
            option = Validator.readInteger(sc, "Elija una opcion: ");

            try {
                switch (option) {
                    case 1 -> menu.addProduct();
                    case 2 -> menu.listProducts();
                    case 3 -> menu.findProduct();
                    case 4 -> menu.updateProduct();
                    case 5 -> menu.removeProduct();
                    case 6 -> System.out.println("¡Nos vemos!");
                    default -> System.out.println("Opcion invalida. Elija un número del 1 al 6.");
                }
            } catch (ProductNotFoundException | InsufficientStockException e) {
                System.out.println(e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Dato invalido: " + e.getMessage());
            }

            System.out.println();

        } while (option != 6);

        sc.close();
    }

    private static void loadTestData(ProductService service) {
        service.saveProduct(new Product("Te de boldo 100 saquitos", 4500, 30, "Bebidas"));
        service.saveProduct(new Product("Yerba mate 1kg", 3200, 50, "Bebidas"));
        service.saveProduct(new Product("Bizcochitos de grasa", 1850, 100, "Almacén"));
        service.saveProduct(new Product("Pan rallado 1kg", 6700, 20, "Almacén"));
        service.saveProduct(new Product("Alfajor de pasta de mani", 1000, 15, "Golosinas"));
        System.out.println("Test products succesfully loaded.\n");
    }
}