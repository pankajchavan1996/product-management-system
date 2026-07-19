package com.product.api.service;

import com.product.api.pojo.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {

    private ProductService productService;

    @BeforeEach
    void setUp() {
        // Since there are no dependencies to inject, we can just instantiate it directly
        productService = new ProductService();
    }

    @Test
    void testGetAllProducts_ShouldReturnExactlySixProducts() {
        // When
        List<Product> products = productService.getAllProducts();

        // Then
        assertNotNull(products, "The product list should not be null");
        assertEquals(6, products.size(), "The method should return exactly 6 products from the hardcoded list");
    }

    @Test
    void testGetAllProducts_ShouldContainSpecificItems() {
        // When
        List<Product> products = productService.getAllProducts();

        // Then - Validate the first product details
        Product firstProduct = products.get(0);
        assertEquals("Hard Disk", firstProduct.getName());
        assertEquals(1000.00, firstProduct.getPrice());
        assertEquals(2, firstProduct.getQuantity());
        assertEquals("HP", firstProduct.getCompanyName());

        // Then - Validate another key product from the list to ensure all data maps properly
        Product secondProduct = products.get(1);
        assertEquals("Monitor", secondProduct.getName());
        assertEquals(35000.00, secondProduct.getPrice());
        assertEquals("Dell", secondProduct.getCompanyName());
    }

    @Test
    void testGetAllProducts_ShouldGenerateUniqueIdsForEachProduct() {
        // When
        List<Product> products = productService.getAllProducts();

        // Then - Ensure that the constructor's ID generation kicked in correctly for all list elements
        for (Product product : products) {
            assertNotNull(product.getId(), "Every product in the returned list must have a generated ID");
        }

        // Verify that the first two items don't share the same ID
        assertNotEquals(products.get(0).getId(), products.get(1).getId(), "Product IDs must be unique");
    }
}