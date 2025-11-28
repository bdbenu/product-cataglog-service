package com.bd.benu.product.model;

import java.util.List;

public interface IProductService {
	
	Product getProductById(Long id);

    List<Product> getAllProducts();

    Product createProduct(Product product);

}
