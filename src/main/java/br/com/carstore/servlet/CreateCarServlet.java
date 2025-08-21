package br.com.carstore.servlet;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/create-car")
public class CreateCarServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        response.setContentType("application/json;charset=UTF-8");

        StringBuilder jsonBuffer = new StringBuilder();
        String line;

        try (BufferedReader reader = request.getReader()) {
            while ((line = reader.readLine()) != null) {
                jsonBuffer.append(line);
            }
        }

        JsonObject jsonResponse = new JsonObject();
        try {
            JsonObject jsonObject = JsonParser.parseString(jsonBuffer.toString()).getAsJsonObject();
            String carName = jsonObject.get("car-name").getAsString();

            System.out.println("Car Name received: " + carName);


            jsonResponse.addProperty("status", "success");
            jsonResponse.addProperty("message", "Carro " + carName + " registrado com sucesso!");

            response.setStatus(HttpServletResponse.SC_OK);

        } catch (Exception e) {

            jsonResponse.addProperty("status", "error");
            jsonResponse.addProperty("message", "Erro ao processar JSON: " + e.getMessage());

            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }

        try (PrintWriter out = response.getWriter()) {
            out.print(jsonResponse.toString());
        }
    }
}