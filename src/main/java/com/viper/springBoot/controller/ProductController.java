package com.viper.springBoot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.viper.springBoot.model.Product;
import com.viper.springBoot.service.ProductService;

@RestController
public class ProductController {

    @Autowired // it will auto wire the classes and make the objects by itself 
    ProductService service ;


   @GetMapping("/products")
    public List<Product> getProducts () {
        return service.getProducts() ;
    }

    
    @GetMapping("/products/{prodId}")
    public Product getProductById( @PathVariable int prodId) {
        return service.getProductsById(prodId); // calling getPrpoductsId method from ProductService 


    }

    @PostMapping("/products")
    public void addProduct(@RequestBody Product prod) {
        service.addProduct(prod);
        System.out.println(prod);
    }
    @PutMapping("/products")
    public void updateProduct(@RequestBody Product prod) {
        service.updateProduct(prod);


    }
    @DeleteMapping("/products/{prodId}")
    public void deleteProduct(@PathVariable int prodId) {
        service.deleteProduct(prodId);
    }



    

}
