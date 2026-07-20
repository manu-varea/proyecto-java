package com.manuv.entrega.service;

import com.manuv.entrega.exception.ProductNotFoundException;
import com.manuv.entrega.model.Product;
import com.manuv.entrega.util.Validator;

import java.util.ArrayList;
import java.util.List;

public class ProductService {

    private List<Product> products = new ArrayList<>();
    private static int idCount = 1;

    public Product saveProduct(Product p) {
        Validator.validateName(p.getName());
        Validator.validatePrice(p.getPrice());
        Validator.validateStock(p.getStock());
        Validator.validateCategory(p.getCategory());

        p.setId(idCount);
        idCount++;

        products.add(p);
        return p;
    }

    public List<Product> listAll() {
        return products;
    }

    public Product getById(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        throw new ProductNotFoundException("No se encontro un producto con el id " + id);
    }

    public Product update(int id, Product data) {

        Product p = getById(id);

        Validator.validateName(data.getName());
        Validator.validatePrice(data.getPrice());
        Validator.validateStock(data.getStock());
        Validator.validateCategory(data.getCategory());

        p.setName(data.getName());
        p.setPrice(data.getPrice());
        p.setStock(data.getStock());
        p.setCategory(data.getCategory());

        return p;
    }

    public void remove(int id) {
        Product p = getById(id);
        products.remove(p);
    }
}
