package com.example.Spring_Boot_REST_API.controller;

import com.example.Spring_Boot_REST_API.dto.ProductDTO;
import com.example.Spring_Boot_REST_API.model.Product;
import com.example.Spring_Boot_REST_API.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    private ProductDTO toDTO(Product product) {
        return new ProductDTO(product.getId(), product.getName(), product.getPrice());
    }

    private Product toEntity(ProductDTO dto) {
        return new Product(dto.getId(), dto.getName(), dto.getPrice());
    }

    @GetMapping
    public List<ProductDTO> getAll() {
        return service.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ProductDTO getById(@PathVariable Long id) {
        return toDTO(service.findById(id));
    }

    @PostMapping
    public ProductDTO create(@Valid @RequestBody ProductDTO dto) {
        Product saved = service.create(toEntity(dto));
        return toDTO(saved);
    }

    @PutMapping("/{id}")
    public ProductDTO update(@PathVariable Long id, @Valid @RequestBody ProductDTO dto) {
        Product updated = service.update(id, toEntity(dto));
        return toDTO(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
