package com.viper.springBoot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.viper.springBoot.model.Product;
import com.viper.springBoot.repository.ProductRepo;



@Service
public class ProductService {


    @Autowired
    ProductRepo repo ;

    // adding products to the list of the products as array 
    // List <Product> products = new ArrayList<>(Arrays.asList(new Product( 101 , "monitor" , 1234) , new Product(1567, "Laptop", 46333)));


     
    public List <Product> getProducts() { // function to get the products 
        return repo.findAll();
    }

    public Product getProductsById(int prodId) { // function to get products by ID 
        // return products.stream().filter(p -> p.getProdId() == prodId).findFirst().orElse(new Product(100, "No item found ", 0)); // this line means first find the product if the p.getProdId == to the prodId given by the client , if that exist then give me the first one orelse make the new product 

        return repo.findById(prodId).orElse(new Product(0, "No items found ", 0));

    }

    public void addProduct(Product prod) {
        repo.save(prod);    // Products is the name of the list  
    }

    public void updateProduct(Product prod) {
       repo.save(prod);

    }

    public void deleteProduct( int prodId) {
        repo.deleteById(prodId);;
        



    }

}
