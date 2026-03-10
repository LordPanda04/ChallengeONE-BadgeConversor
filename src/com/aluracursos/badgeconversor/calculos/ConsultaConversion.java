package com.aluracursos.badgeconversor.calculos;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaConversion {

    public double obtenerTasa(String monedaBase, String monedaObjetivo) {
        String urlFinal = "https://v6.exchangerate-api.com/v6/77c7b5c5c42149cb6a633de4/pair/"
                + monedaBase + "/" + monedaObjetivo;

        HttpClient cliente = HttpClient.newHttpClient();

        HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(URI.create(urlFinal))
                .GET()
                .build();

        try {
            HttpResponse<String> respuesta = cliente.send(solicitud, HttpResponse.BodyHandlers.ofString());

            JsonElement elemento = JsonParser.parseString(respuesta.body());
            JsonObject objectRoot = elemento.getAsJsonObject();

            return objectRoot.get("conversion_rate").getAsDouble();

        } catch (IOException | InterruptedException e) {
            System.out.println("Ocurrió un error al conectar con la API: " + e.getMessage());
            throw new RuntimeException("No se pudo obtener la tasa de cambio.");
        }
    }
}