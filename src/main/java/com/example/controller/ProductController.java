package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.entity.Product;
import com.example.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

 @Autowired
 ProductService service;

 @PostMapping("/add")
 public String addProduct(@RequestBody Product p){
  service.saveProduct(p);
  return "Product Added";
 }

 @GetMapping("/all")
 public List<Product> getProducts(){
  return service.getAllProducts();
 }

}