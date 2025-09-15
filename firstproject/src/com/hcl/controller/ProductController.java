package com.hcl.controller;

import com.hcl.model.Product;

public class ProductController {
	Product pr = new Product();
	public void addProduct() {
	
	pr.setProdId(200);
	pr.setProdName("TV");
	}
	
	public void viewProduct() {
	System.out.println(pr.getProdId());
	System.out.println(pr.getProdName());
	}
}
