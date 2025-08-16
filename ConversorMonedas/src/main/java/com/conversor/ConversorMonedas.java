package com.conversor;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class ConversorMonedas {
    private static final String API_KEY = "https://v6.exchangerate-api.com/v6/9578a7a8ac8f68d5794181fc/latest/USD"; 
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("=== Conversor de Monedas ===");
            System.out.print("Moneda base (ej: USD, EUR, MXN): ");
            String base = sc.nextLine().toUpperCase();

            System.out.print("Moneda destino (ej: USD, EUR, MXN): ");
            String destino = sc.nextLine().toUpperCase();

            System.out.print("Cantidad a convertir: ");
            double cantidad = sc.nextDouble();

            // 1. Llamada a la API
            String urlStr = BASE_URL + API_KEY + "/latest/" + base;
            URL url = new URL(urlStr);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            // 2. Parseo de respuesta JSON
            InputStreamReader reader = new InputStreamReader(con.getInputStream());
            JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();

            if (!json.get("result").getAsString().equals("success")) {
                System.out.println("Error en la consulta: " + json);
                return;
            }

            // 3. Filtrar moneda de interés
            JsonObject rates = json.getAsJsonObject("conversion_rates");
            if (!rates.has(destino)) {
                System.out.println("La moneda destino no existe en la API.");
                return;
            }

            double tasa = rates.get(destino).getAsDouble();

            // 4. Calcular conversión
            double resultado = cantidad * tasa;

            // 5. Mostrar resultado
            System.out.printf("%.2f %s = %.2f %s%n", cantidad, base, resultado, destino);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}

