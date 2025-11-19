package com.tagpatrol.gpt_descripciones.controller;




import com.tagpatrol.gpt_descripciones.OpenAIService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;


@RestController
@RequestMapping("/api")
public class AnalisisController {

    private final OpenAIService openAIService;

    public AnalisisController(OpenAIService openAIService) {
        this.openAIService = openAIService;
    }

    @PostMapping(
            value = "/analizar",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<List<String>> analizarFoto(
            @RequestParam("imagen") MultipartFile imagen) {

        try {
            // Convertir imagen a base64
            String base64 = Base64.getEncoder().encodeToString(imagen.getBytes());

            // Respuesta de OpenAI
            String respuesta = openAIService.analizarImagen(base64);

            // ---- SEPARAR RESPUESTA EN LISTA ----
            // Divide por "1.", "2.", "3.", etc.
            String[] partes = respuesta.split("\\d+\\.");

            List<String> descripciones = new ArrayList<>();

            for (String parte : partes) {
                String limpio = parte.trim();
                if (!limpio.isEmpty()) {
                    descripciones.add(limpio);
                }
            }

            // Limitar a 3 elementos
            if (descripciones.size() > 3) {
                descripciones = descripciones.subList(0, 3);
            }

            return ResponseEntity.ok(descripciones);

        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(List.of("Error procesando la imagen: " + e.getMessage()));
        }
    }
}
