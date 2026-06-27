package com.johnschmidt.vendorhub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record LineItemRequest(
        @NotBlank(message = "SKU is required") String sku,

        @NotNull(message = "quantity is required") @Positive(message = "quantity must be greater than zero") Integer quantity,

        @NotNull(message = "unitPrice is required") @Positive(message = "unitPrice must be greater than zero") BigDecimal unitPrice

) {

}
