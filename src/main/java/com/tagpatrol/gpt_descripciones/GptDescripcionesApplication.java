package com.tagpatrol.gpt_descripciones;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;


@SpringBootApplication
public class GptDescripcionesApplication extends SpringBootServletInitializer {

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        return builder.sources(GptDescripcionesApplication.class);
    }

    public static void main(String[] args) {
        SpringApplication.run(GptDescripcionesApplication.class, args);
    }
}