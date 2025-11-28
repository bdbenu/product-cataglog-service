package com.bd.benu.product.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bd.benu.product.model.IProductService;
import com.bd.benu.product.model.Product;

@Service
public class FakeStoreProductService implements IProductService{

	@Override
	public Product getProductById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Product> getAllProducts() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Product createProduct(Product product) {
		// TODO Auto-generated method stub
		return null;
	}

}
