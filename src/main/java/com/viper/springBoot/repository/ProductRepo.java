package com.viper.springBoot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.viper.springBoot.model.Product;

@Repository
public interface ProductRepo extends JpaRepository < Product , Integer > {

}
