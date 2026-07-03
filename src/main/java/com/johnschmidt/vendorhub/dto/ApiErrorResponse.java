package com.johnschmidt.vendorhub.dto;

import java.time.OffsetDateTime;
import java.util.List;

// This gives the API a professional error structure
public record ApiErrorResponse(
        String integrationStatus,
        String message,
        int status,
        String path,
        OffsetDateTime timestamp,
        List<String> errors) {

}
