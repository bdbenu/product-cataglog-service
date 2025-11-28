package com.bd.benu.product.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.bd.benu.product.model.IProductService;

@RestController
public class ProductController {

	@Autowired
	private IProductService productService;
	
	

}
