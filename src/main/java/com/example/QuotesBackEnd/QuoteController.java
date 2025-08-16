package com.example.QuotesBackEnd;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpHeaders;


@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class QuoteController {
    private final RestTemplate restTemplate = new RestTemplate();
    private final String API_KEY = "2msO8kMPhuXD+BThmbZFhw==tgbuBS4zR1OsbTnf";

    @GetMapping("/api/quote")
    public String getRandomQuote() {
        String apiUrl = "https://api.api-ninjas.com/v1/quotes";
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Api-Key", API_KEY);
        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<String> response = restTemplate.exchange(
                apiUrl,
                HttpMethod.GET,
                entity,
                String.class
        );

        return response.getBody();
    }
}
