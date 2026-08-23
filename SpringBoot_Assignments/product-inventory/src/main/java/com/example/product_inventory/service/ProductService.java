package com.example.product_inventory.service;

import com.example.product_inventory.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private List<Product> products = new ArrayList<>();

    public Product addProduct(Product product) {
        products.add(product);
        return product;
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Product getProductById(int productId) {
        for (Product product : products) {
            if (product.getProductId() == productId) {
                return product;
            }
        }
        return null;
    }

    public Product updateProduct(int productId, Product updatedProduct) {
        for (Product product : products) {
            if (product.getProductId() == productId) {

                product.setProductName(updatedProduct.getProductName());
                product.setCategory(updatedProduct.getCategory());
                product.setStock(updatedProduct.getStock());
                product.setPrice(updatedProduct.getPrice());

                return product;
            }
        }
        return null;
    }

    public boolean deleteProduct(int productId) {
        return products.removeIf(product -> product.getProductId() == productId);
    }
}