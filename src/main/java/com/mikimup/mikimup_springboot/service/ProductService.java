package com.mikimup.mikimup_springboot.service;

import com.mikimup.mikimup_springboot.model.Product;
import com.mikimup.mikimup_springboot.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Integer id) {
        return productRepository.findById(id).orElse(null);
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public Product updateProduct(Integer id, Product updated) {
        return productRepository.findById(id).map(existing -> {
            existing.setNama(updated.getNama());
            existing.setHarga(updated.getHarga());
            existing.setStok(updated.getStok());
            return productRepository.save(existing);
        }).orElse(null);
    }

    public void deleteProduct(Integer id) {
        productRepository.deleteById(id);
    }
}