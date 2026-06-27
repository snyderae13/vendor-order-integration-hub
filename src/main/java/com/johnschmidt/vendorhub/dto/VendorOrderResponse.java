package com.johnschmidt.vendorhub.dto;

public record VendorOrderResponse(
        String integrationStatus,
        String message,
        String externalOrderId) {
}