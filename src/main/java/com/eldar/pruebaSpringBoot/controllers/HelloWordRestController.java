package com.eldar.pruebaSpringBoot.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWordRestController {


    @GetMapping({"/hello", "/hola", "/hw"})
    public String helloWord(){
        return "Hello, Word!";
    }
}
