package com.hcl.view;

import com.hcl.controller.ProductController;
import com.hcl.model.Product;

public class MainClass {

	public static void main(String[] args) {

		ProductController pc = new ProductController();
		pc.addProduct();
		pc.viewProduct();
	
	
	}

}

