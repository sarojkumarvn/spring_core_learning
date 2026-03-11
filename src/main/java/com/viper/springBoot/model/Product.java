package com.viper.springBoot.model;

import jakarta.persistence.*;
import lombok.*;


// Every entity must have the primary key 
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer prodId;

    private String prodName;
    private int price;

}