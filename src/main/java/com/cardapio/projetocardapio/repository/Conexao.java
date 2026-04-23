/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cardapio.projetocardapio.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



/**
 *
 * @author farma
 */
public class Conexao {
    public static final String url = "jdbc:mysql://localhost:3006/db_cardapio";
    public static final String user = "root";
    public static final String senha = "caca010109";
    private static Connection conn = null;
    private Conexao() {
    }
    
    public static synchronized Connection conectar() {
        try {
            
            if(conn == null || conn.isClosed()){
                conn = DriverManager.getConnection(url, user, senha);
            } else{
                
            }
        } catch(SQLException e){
            e.printStackTrace();
        }
        return conn;
    }
    
    
}
