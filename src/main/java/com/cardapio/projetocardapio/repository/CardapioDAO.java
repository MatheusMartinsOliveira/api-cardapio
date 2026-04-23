/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cardapio.projetocardapio.repository;

import com.cardapio.projetocardapio.model.CardapioDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author farma
 */
public class CardapioDAO {
    public List<CardapioDTO> listar() {
        List<CardapioDTO> dados = new ArrayList();
        
        try{
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;
            ResultSet rs = null;
            
            stmt = conn.prepareStatement("select * from itens");
            rs = stmt.executeQuery();
            
            while(rs.next()){
                CardapioDTO cardapio = new CardapioDTO();
                cardapio.setId(rs.getInt("id"));
                cardapio.setNome(rs.getString("nome"));
                cardapio.setPreco(rs.getDouble("preco"));
                cardapio.setCategoria(rs.getString("categoria"));
                cardapio.setDisponível(rs.getBoolean("disponivel"));
                dados.add(cardapio);
            }
        } catch(SQLException e){
            e.printStackTrace();
        } return dados;
    }
    public void adicionar(CardapioDTO cardapio) {
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;
            
            stmt = conn.prepareStatement("insert into itens(nome, preco, categoria, disponivel) values (?, ?, ?, ?, ?) ");
            stmt.setString(1, cardapio.getNome());
            stmt.setDouble(2, cardapio.getPreco());
            stmt.setString(3, cardapio.getCategoria());
            stmt.setBoolean(4, cardapio.getDisponivel());
            stmt.executeUpdate();
            
        } catch(SQLException e){
            e.printStackTrace();
        }
    }

}
