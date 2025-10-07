package org.example;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import org.json.JSONArray;
import org.json.JSONObject;

public class RickAndMortyAPI {
    public static void main(String[] args) throws IOException {
        String apiUrl = "https://rickandmortyapi.com/api/character/?gender=Male";
        HttpURLConnection conn = (HttpURLConnection) new URL(apiUrl).openConnection();
        conn.setRequestMethod("GET");
        conn.connect();

        Scanner sc = new Scanner(conn.getInputStream());
        StringBuilder json = new StringBuilder();
        while (sc.hasNext()) {
            json.append(sc.nextLine());
        }
        sc.close();

        JSONObject obj = new JSONObject(json.toString());
        JSONArray results = obj.getJSONArray("results");
        for (int i = 0; i < results.length(); i++) {
            JSONObject character = results.getJSONObject(i);
            System.out.println("Nombre: " + character.getString("name"));
            System.out.println("Estado: " + character.getString("status"));
            System.out.println("Imagen: " + character.getString("image"));
            System.out.println("Origen: " + character.getJSONObject("origin").getString("name"));
            System.out.println("Género: " + character.getString("gender"));
            System.out.println("Tipo: " + character.getString("type"));
            System.out.println("-----");
        }
    }
}

