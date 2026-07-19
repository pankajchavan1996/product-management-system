package com.product.api.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.product.api.pojo.Product;

@Service
public class ProductService {
	
	private List<Product> productList(){
		List<Product> products = new ArrayList<>();
		products.add(new Product("Hard Disk",1000.00,2,"HP"));
		products.add(new Product("Monitor",35000.00,17,"Dell"));
		products.add(new Product("Monitor",30000.00,8,"HP"));
		products.add(new Product("Mouse",500.00,37,"Dell"));
		products.add(new Product("Key Board",700.00,2,"HP"));
		products.add(new Product("RAM",1500.00,2,"HP"));
		return products;
	}
	
	public List<Product> getAllProducts(){
		return productList();
	}

}
