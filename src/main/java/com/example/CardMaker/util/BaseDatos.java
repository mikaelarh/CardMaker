/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package com.example.CardMaker.util;

/**
 *
 * @author AMTI00533
 */
public enum BaseDatos {
    
    BaseDatos("handheld.");
    
    private final String database;

    private BaseDatos(String database) {
        this.database = database;
    }

    public String getDatabase() {
        return database;
    }
}
