package com.example.CardMaker.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.InputStream;

public class Conexion {
    private static Connection conexion;

    public static Connection getConexion() {
        if (conexion == null) {
            try {
                // Cargar el archivo de propiedades
                Properties props = new Properties();
                InputStream input = Conexion.class.getClassLoader().getResourceAsStream("application.properties");
                if (input == null) {
                    throw new RuntimeException("No se encontró el archivo db.properties en resources");
                }
                props.load(input);

                // Obtener propiedades
                String url = props.getProperty("db.url");
                String user = props.getProperty("db.username");
                String pass = props.getProperty("db.password");

                // Crear conexión
                conexion = DriverManager.getConnection(url, user, pass);

            } catch (SQLException e) {
                e.printStackTrace();
                throw new RuntimeException("Error al conectar a la base de datos: " + e.getMessage());
            } catch (Exception ex) {
                ex.printStackTrace();
                throw new RuntimeException("Error al cargar propiedades: " + ex.getMessage());
            }
        }
        return conexion;
    }
}
