package com.manuv.entrega.ui;

import com.manuv.entrega.model.Product;
import com.manuv.entrega.service.ProductService;
import com.manuv.entrega.util.Validator;

import java.util.List;
import java.util.Scanner;


public class Menu {

    private final Scanner sc;
    private final ProductService service;

    public Menu(Scanner sc, ProductService service) {
        this.sc = sc;
        this.service = service;
    }

    public void showMenu() {
        System.out.println("======= Gestion de productos -- manuel =======");
        System.out.println("1) Agregar producto");
        System.out.println("2) Listar productos");
        System.out.println("3) Buscar producto por ID");
        System.out.println("4) Actualizar producto");
        System.out.println("5) Eliminar producto");
        System.out.println("6) Salir");
        System.out.println("==============================================");
    }

    public void addProduct() {
        System.out.println("--- Nuevo producto ---");
        String name = Validator.readString(sc, "Nombre: ");
        double price = Validator.readDouble(sc, "Precio: ");
        int stock = Validator.readInteger(sc, "Stock: ");
        String category = Validator.readString(sc, "Categoria: ");

        Product p = new Product(name, price, stock, category);
        Product saved = service.saveProduct(p);

        System.out.println("Producto agregado correctamente con id " + saved.getId());
    }

    public void listProducts() {
        List<Product> list = service.listAll();

        if (list.isEmpty()) {
            System.out.println("No hay productos cargados.");
            return;
        }

        System.out.println("--- Catalogo ---");
        for (Product p : list) {
            System.out.println(p);
        }
    }

    public void findProduct() {
        int id = Validator.readInteger(sc, "Ingrese el id del producto: ");
        Product p = service.getById(id);
        System.out.println("Producto encontrado: " + p);
    }

    public void updateProduct() {
        int id = Validator.readInteger(sc, "Ingrese el id del producto a actualizar: ");

        Product current = service.getById(id);
        System.out.println("Datos actuales: " + current);

        System.out.println("--- Ingrese los nuevos datos ---");
        String name = Validator.readString(sc, "Nombre: ");
        double price = Validator.readDouble(sc, "Precio: ");
        int stock = Validator.readInteger(sc, "Stock: ");
        String category = Validator.readString(sc, "Categoria: ");

        Product data = new Product(name, price, stock, category);
        Product updated = service.update(id, data);

        System.out.println("Producto actualizado: " + updated);
    }

    public void removeProduct() {
        int id = Validator.readInteger(sc, "Ingrese el id del producto a eliminar: ");
        service.remove(id);
        System.out.println("Producto eliminado.");
    }
}