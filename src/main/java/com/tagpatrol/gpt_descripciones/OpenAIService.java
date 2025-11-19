package com.tagpatrol.gpt_descripciones;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
@Service
public class OpenAIService {

    private final WebClient webClient;

    public OpenAIService(@Value("${openai.api.key}") String apiKey) {
        this.webClient = WebClient.builder()
                .baseUrl("https://api.openai.com/v1")
                .defaultHeader("Authorization", "Bearer " + apiKey)
                .defaultHeader("Content-Type", "application/json")
                .build();
    }

    public String analizarImagen(String base64Image) {

        Map<String, Object> request = Map.of(
                "model", "gpt-4o-mini",
                "input", List.of(
                        Map.of(
                                "role", "user",
                                "content", List.of(
                                        Map.of(
                                                "type", "input_text",
                                                "text", "Actúa como un inspector técnico especializado en seguridad industrial. Analiza la imagen y devuelve exactamente 3 posibles anomalías, peligros o riesgos visibles.\n\nFormato OBLIGATORIO de la respuesta:\n1. Descripción breve del riesgo.\n2. Descripción breve del riesgo.\n3. Descripción breve del riesgo.\n\nNo incluyas conclusiones, advertencias adicionales ni texto fuera de las 3 opciones."
                                        ),
                                        Map.of(
                                                "type", "input_image",
                                                "image_url", "data:image/jpeg;base64," + base64Image
                                        )
                                )
                        )
                )
        );

        try {
            Map response = webClient.post()
                    .uri("/responses")
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            // La respuesta viene en response.output[0].content[0].text
            List output = (List) response.get("output");
            Map first = (Map) output.get(0);
            List content = (List) first.get("content");
            Map textBlock = (Map) content.get(0);

            return (String) textBlock.get("text");

        } catch (Exception e) {
            e.printStackTrace();
            return "Error al analizar la imagen: " + e.getMessage();
        }
    }
}