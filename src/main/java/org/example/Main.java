package org.example;

import com.azure.core.util.Configuration;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Arrays;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        String key = Configuration.getGlobalConfiguration().get("GITHUB_TOKEN");
        System.out.println("key: <"+key+">");
        // 1. Create an HttpClient instance
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1) // Use HTTP 1.1 (HTTP/2 is default in some cases)
                .connectTimeout(Duration.ofSeconds(10)) // Set connection timeout
                .build();

        // 2. Create an HttpRequest instance
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://models.github.ai/inference/chat/completions")) // Specify the target URI
                .POST(HttpRequest.BodyPublishers.ofString("{\"model\":\"openai/gpt-4o\",\"messages\":[{\"role\":\"user\",\"content\":\"What is the capital of France?\"}]}")) // Set the method to GET (this is the default)
                .header("Accept", "application/vnd.github+json") // Add headers if needed
                .header("Authorization", "Bearer "+key) // Add headers if needed
                .header("X-Github-Api-Version", "2022-11-28") // Add headers if needed
                .header("Content-Type", "application/json") // Add headers if needed
                .build();

        try {
            // 3. Send the request synchronously and receive the response
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // 4. Process the response
            System.out.println("Status Code: " + response.statusCode());
            System.out.println("Response Body: " + response.body());
            ObjectMapper objectMapper = new ObjectMapper();
            Map<String, Object> map = objectMapper.readValue(response.body(), new com.fasterxml.jackson.core.type.TypeReference<Map<String, Object>>(){});
            System.out.println(objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(map));

        } catch (IOException | InterruptedException e) {
            // Handle exceptions related to I/O or the thread being interrupted
            e.printStackTrace();
        }
    }
}