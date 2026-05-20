package com.restaurant.session05bai4.controller;

import jakarta.validation.Valid;
import com.restaurant.session05bai4.entity.Product;
import com.restaurant.session05bai4.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(
            @PathVariable Long id,
            @Valid @RequestBody Product newProduct
    ) {

        return repository.findById(id)
                .map(product -> {
                    product.setName(newProduct.getName());
                    product.setPrice(newProduct.getPrice());

                    Product updated = repository.save(product);

                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Product> patch(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates
    ) {

        return repository.findById(id)
                .map(product -> {

                    if (updates.containsKey("name")) {
                        product.setName((String) updates.get("name"));
                    }

                    if (updates.containsKey("price")) {
                        product.setPrice(
                                Double.parseDouble(updates.get("price").toString())
                        );
                    }

                    Product updated = repository.save(product);

                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        return repository.findById(id)
                .map(product -> {
                    repository.delete(product);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}