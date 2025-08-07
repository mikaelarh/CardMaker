package com.example.CardMaker.api;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import org.json.JSONArray;

public class ObtenerEmpleadosAPI {

    public JSONArray obtenerEmpleados(String nombre_apellido) throws Exception {
        //String urlString = "https://app.eurocot.com.mx:8443/american/obtenerDatosEmpleado";
        String urlString = "http://192.168.1.117:8080/Principal/obtenerDatosEmpleado";

        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
        conn.setDoOutput(true);

        // Parámetros tipo formulario como en Android
        String urlParams = "base=handheld.&nombre_apellido=" + nombre_apellido;

        try (OutputStream os = conn.getOutputStream()) {
            byte[] input = urlParams.getBytes("utf-8");
            os.write(input, 0, input.length);
        }

        // Leer respuesta
        StringBuilder response = new StringBuilder();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(conn.getInputStream(), "utf-8"))) {
            String line;
            while ((line = br.readLine()) != null) {
                response.append(line.trim());
            }
        }

        return new JSONArray(response.toString());
    }
}
