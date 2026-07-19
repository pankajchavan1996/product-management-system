package com.product.api.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.hasSize;

// CORRECTED: Imported 'content' from the servlet.result package instead of web.client
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
// CORRECTED: The proper package for WebMvcTest
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.product.api.pojo.Product;
import com.product.api.service.ProductService;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService; 

    @Test
    public void testGetProducts_ShouldReturnListOfProducts() throws Exception {
        // 1. Arrange
        Product p1 = new Product("Wireless Mouse", 25.50, 100, "LogiTech");
        Product p2 = new Product("Mechanical Keyboard", 89.99, 50, "KeyChron");
        List<Product> mockProductList = Arrays.asList(p1, p2);

        Mockito.when(productService.getAllProducts()).thenReturn(mockProductList);

        // 2. Act & Assert
        mockMvc.perform(get("/products"))
                .andExpect(status().isOk()) 
                .andExpect(content().contentType(MediaType.APPLICATION_JSON)) 
                
                // Assert structural data using JsonPath
                .andExpect(jsonPath("$", hasSize(2))) 
                .andExpect(jsonPath("$[0].name", is("Wireless Mouse")))
                .andExpect(jsonPath("$[0].price", is(25.50)))
                .andExpect(jsonPath("$[0].companyName", is("LogiTech")))
                
                .andExpect(jsonPath("$[1].name", is("Mechanical Keyboard")))
                .andExpect(jsonPath("$[1].quantity", is(50)));
    }
}