package com.vinsguru.tripadvisor.client;

import com.vinsguru.tripadvisor.dto.LocalRecommendations;
import lombok.RequiredArgsConstructor;
import org.springframework.web.client.RestClient;

@RequiredArgsConstructor
public class LocalServiceRecommendationClient {

    private final RestClient client;

    public LocalRecommendations getRecommendations(String airportCode){
        return this.client.get()
                .uri("{airportCode}",airportCode)
                .retrieve()
                .body(LocalRecommendations.class);
    }
}
