package com.baozi.store.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, String> inicio() {
        return Map.of(
                "mensagem", "API Baozi Store ativa",
                "clientes", "/clientes",
                "produtos", "/produtos",
                "pedidos", "/pedidos"
        );
    }
}
