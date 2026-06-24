package com.telusko.simpleWebApp.service;

import com.telusko.simpleWebApp.model.Product;
import com.telusko.simpleWebApp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo repo;

//    List<Product> products=new ArrayList<>(Arrays.asList(new Product(101, "Churos",5000),new Product(102,"Mojito",170),new Product(103,"Pizza",170),new Product(104,"Icecream",170),new Product(105,"Burger",170)));

    public List<Product> getProduct(){

        return repo.findAll();
    }

    public Product getProductById(int prodId) {
        return repo.findById(prodId).orElse(new Product());
    }

    public void addProduct(Product prod){
        repo.save(prod);
    }

    public void updateProduct(Product prod) {
       repo.save(prod);
    }

    public void deleteProd(int prodId) {
       repo.deleteById(prodId);
    }
}
