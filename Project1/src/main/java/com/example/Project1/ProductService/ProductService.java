package com.example.Project1.ProductService;

import java.util.List;

import com.example.Project1.Model.Product;

public interface ProductService {
	
	public Product addProduct(Product product);
	public List<Product> getProducts();
	public Product getProductById(int pId);
	public Product updateProduct(Product product);
	public String deleteProduct(Product pId);

}
