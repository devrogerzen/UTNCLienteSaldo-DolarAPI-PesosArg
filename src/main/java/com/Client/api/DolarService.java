package com.Client.api;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class DolarService {

    private final RestClient restClient = RestClient.builder()
            .baseUrl("https://dolarapi.com")
            .build();

    public DolarResponse obtenerDolarOficial() {
        return restClient.get()
                .uri("/v1/dolares/oficial")
                .retrieve()
                .body(DolarResponse.class);
    }

    public DolarResponse obtenerDolarMep() {
        return restClient.get()
                .uri("/v1/dolares/bolsa")
                .retrieve()
                .body(DolarResponse.class);
    }
}
