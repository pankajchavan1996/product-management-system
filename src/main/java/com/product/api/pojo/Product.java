package com.product.api.pojo;

import java.util.concurrent.ThreadLocalRandom;

public class Product {
	private String name;
	private Double price;
	private Integer quantity;
	private String companyName;
	private Integer id; 
	
	public String getName() {
		return name;
	}
	public Double getPrice() {
		return price;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public String getCompanyName() {
		return companyName;
	}
	public Integer getId() {
		return id;
	}
	@Override
	public String toString() {
		return "Product [ id=" + id + ", name=" + name + ", price=" + price + ", quantity=" + quantity + ", companyName=" + companyName
				 + "]";
	}
	public Product(String name, Double price, Integer quantity, String companyName) {
		super();
		this.id = ThreadLocalRandom.current().nextInt(100_000, 1_000_000);;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
		this.companyName = companyName;
	}
	
	
	

}
