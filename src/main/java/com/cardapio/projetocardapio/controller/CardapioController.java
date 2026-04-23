/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cardapio.projetocardapio.controller;

import com.cardapio.projetocardapio.model.CardapioDTO;
import com.cardapio.projetocardapio.service.CardapioService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author farma
 */
@RestController
public class CardapioController {
    
    @Autowired
    private CardapioService service;
    
    @GetMapping("/listarcardapio")
    public List<CardapioDTO> lerTodos(){
        return service.lerTodos();
    }
    
    @PostMapping("/adicionarcardapio")
    public String adicionar(@RequestBody CardapioDTO cardapio){
        service.adicionar(cardapio);
        return "Cardapio adicionado com sucesso!";
    }
}
