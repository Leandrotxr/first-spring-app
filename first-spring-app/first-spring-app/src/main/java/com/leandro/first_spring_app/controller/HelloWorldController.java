package com.leandro.first_spring_app.controller;

import com.leandro.first_spring_app.domain.User;
import com.leandro.first_spring_app.service.HelloWorldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
// STATELESS -> a cada nova requisição, eu recebo todas as informações que eu precio para fazer aquela funcionalidade que o cliente está pedindo
// STATEFULL -> estado de cada cliente é mantido no servidor (gera um token)
@RequestMapping("/hello-world")
public class HelloWorldController {
    //post, get, put, delete, patch, options, head

    @Autowired
    private HelloWorldService helloWorldService;

    /*public HelloWorldController(HelloWorldService helloWorldService) {
        this.helloWorldService = helloWorldService;
    } com construtor*/

    @GetMapping
    public String HelloWorld() {
        return helloWorldService.HelloWorldService("Leandro");
    }

    @PostMapping("/{id}")
    public String HelloWorldPost(@PathVariable("id") String id, @RequestParam(value = "filter", defaultValue = "nenhum filtro") String filter,@RequestBody User body) {
        //return "Helow world" + body.getName() + id;
        return "Helow world" + filter;
    }
}
