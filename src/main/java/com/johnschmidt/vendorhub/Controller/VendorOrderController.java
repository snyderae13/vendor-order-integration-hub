package com.johnschmidt.vendorhub.Controller;

import com.johnschmidt.vendorhub.dto.VendorOrderRequest;
import com.johnschmidt.vendorhub.dto.VendorOrderResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vendor-orders")
public class VendorOrderController {

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public VendorOrderResponse receiveVendorOrder(@Valid @RequestBody VendorOrderRequest request) {
        return new VendorOrderResponse(
                "ACCEPTED",
                "Vendor order received successfully",
                request.externalOrderId());
    }
}