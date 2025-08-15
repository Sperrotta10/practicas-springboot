package com.practica.springboot.primeraApi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class SaludoController {
    
    @GetMapping("/saludar")
    public String Saludo() {
        return "Hola, Mundo!";
    }
}
