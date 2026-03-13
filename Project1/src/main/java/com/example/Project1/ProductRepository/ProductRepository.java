package com.example.Project1.ProductRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Project1.Model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer>{
	
	

}
