package com.viper.springBoot.model;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class My {

        @RequestMapping("/")
        public String greet() {
            return "Hey welcome to my page go to product page then you can see something ! " ;
        }
    

}
