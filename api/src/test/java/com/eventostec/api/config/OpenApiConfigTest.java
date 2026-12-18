package com.eventostec.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class OpenApiConfigTest {

    @Test
    void openApiHasTitleAndVersion() {
        OpenAPI api = new OpenApiConfig().eventosTecOpenAPI();
        assertNotNull(api.getInfo());
        assertEquals("EventosTec API", api.getInfo().getTitle());
        assertEquals("v1", api.getInfo().getVersion());
    }
}
