/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cardapio.projetocardapio.service;

import com.cardapio.projetocardapio.repository.CardapioDAO;
import com.cardapio.projetocardapio.model.CardapioDTO;
import com.cardapio.projetocardapio.repository.CardapioDAO;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author farma
 */
@Service
public class CardapioService {
    
    @Autowired
    private CardapioDAO repository;
    
    public List<CardapioDTO> lerTodos() {
        return repository.listar();
    }
    
    public void adicionar(CardapioDTO cardapio){
        repository.adicionar(cardapio);
    }
}
