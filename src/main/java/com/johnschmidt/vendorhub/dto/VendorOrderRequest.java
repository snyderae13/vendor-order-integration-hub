package com.johnschmidt.vendorhub.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record VendorOrderRequest(
        @NotBlank(message = "vendorId is required") String vendorId,

        @NotBlank(message = "externalOrderId is required") String externalOrderId,

        @NotBlank(message = "buyerName is required") String buyerName,

        @NotBlank(message = "currency is required") String currency,

        @Valid @NotEmpty(message = "lineItems must contain at least one item") List<LineItemRequest> lineItems) {
}