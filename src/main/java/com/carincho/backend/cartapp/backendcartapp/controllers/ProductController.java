package com.carincho.backend.cartapp.backendcartapp.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.carincho.backend.cartapp.backendcartapp.models.entities.Product;
import com.carincho.backend.cartapp.backendcartapp.services.ProductService;

@RestController
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/products")
    public List<Product> listProducts() {
        return productService.findAll();
    }

}
