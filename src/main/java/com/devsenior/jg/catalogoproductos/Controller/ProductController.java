package com.devsenior.jg.catalogoproductos.Controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.jg.catalogoproductos.Model.Product;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private Long idIncremental = 1L;
    private List<Product> products = new ArrayList<>(
            Arrays.asList(
                    new Product(idIncremental++, "Play Station 5", 1_850_350d),
                    new Product(idIncremental++, "Nintendo DS", 300_000d),
                    new Product(idIncremental++, "iPad Pro", 4_365_000d),
                    new Product(idIncremental++, "Camiseta Fútbol Tolima", 210_000d),
                    new Product(idIncremental++, "iPhone 15 Pro Max 256GB", 4_000_000d)));

    @GetMapping
    public List<Product> obtenerProductos() {
        return products;
    }

    @GetMapping("/{id}")
    public Product obtenerProducto(@PathVariable Long id) {
        return products.stream().filter(p -> p.getId() == id).findFirst().orElseThrow();
    }

    @PostMapping
    public Product crearProducto(@RequestBody Product product) {
        if (products.stream().anyMatch(p -> p.getName().equals(product.getName()))) {
            throw new RuntimeException("El nombre del producto ya existe");
        }

        product.setId(idIncremental++);
        products.add(product);
        return product;
    }
}
