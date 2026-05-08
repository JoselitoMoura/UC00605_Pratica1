package pt.uc00605.pratica1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class Teste {

    @GetMapping("/hello")
    public String hello()
    {
        return "Olá Moura - Teste de criação de banco de dados no spring boot - Pratica 1";
    }

    @GetMapping("/pratica1")
    public String pratica1()
    {
        return "Teste da prática 1 de criação de banco de dados no spring boot";
    }
    
}
