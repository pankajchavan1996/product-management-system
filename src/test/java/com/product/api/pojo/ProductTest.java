package com.product.api.pojo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ProductTest {

	@Test
    public void testProductConstructorAndGetters() {
        // Given - Prepare inputs
        String expectedName = "Gaming Mouse";
        Double expectedPrice = 49.99;
        Integer expectedQuantity = 30;
        String expectedCompanyName = "CyberTech";

        // When - Instantiate the object
        Product product = new Product(expectedName, expectedPrice, expectedQuantity, expectedCompanyName);

        // Then - Verify fields match inputs via public getters
        assertEquals(expectedName, product.getName());
        assertEquals(expectedPrice, product.getPrice());
        assertEquals(expectedQuantity, product.getQuantity());
        assertEquals(expectedCompanyName, product.getCompanyName());
    }

    @Test
    public void testIdGeneration() {
        // When - Create two separate products
        Product product1 = new Product("Item A", 10.0, 5, "Company A");
        Product product2 = new Product("Item B", 20.0, 2, "Company B");

        // Then - Verify the ID logic works dynamically
        assertNotNull(product1.getId(), "Product ID should not be null");
        assertNotNull(product2.getId(), "Product ID should not be null");
        
        // Since we are using random values, they shouldn't match
        assertNotEquals(product1.getId(), product2.getId(), "Each product should generate a unique random ID");
    }

    @Test
    public void testToStringImplementation() {
        // Given
        Product product = new Product("Desk", 150.0, 2, "WoodCo");

        // When
        String result = product.toString();

        // Then - Ensure the string includes core properties
        assertTrue(result.contains("Product"), "toString should start with the class name");
        assertTrue(result.contains("name=Desk"));
        assertTrue(result.contains("price=150.0"));
        assertTrue(result.contains("companyName=WoodCo"));
    }

}
