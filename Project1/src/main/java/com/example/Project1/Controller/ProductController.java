package com.example.Project1.Controller;

import java.util.List;
import com.example.Project1.Model.Product;
import com.example.Project1.ProductService.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ProductController {	
	
	@Autowired
	private ProductService productService;

    
	
	@PostMapping("/addProduct")
	public Product addProduct(@RequestBody Product product) {
		return productService.addProduct(product);
	}
	@GetMapping("/products")
	public List<Product> getProducts() {
	    return productService.getProducts();
	    
	}

}
