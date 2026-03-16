package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Product;
import com.example.repository.ProductRepository;

@Service
public class ProductService {

 @Autowired
 ProductRepository repo;

 public List<Product> getAllProducts(){
  return repo.findAll();
 }

 public void saveProduct(Product p){
  repo.save(p);
 }

}