package com.sparta.team4.commerce_payment_system.domain.payment.dto;

import com.sparta.team4.commerce_payment_system.domain.payment.entity.PaymentResult;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record PaymentRequest(
        @NotNull
        Long orderId,
        @NotNull
        PaymentResult result,      // String @NotBlank → PaymentResult @NotNull
        @NotNull
        @PositiveOrZero
        Integer amount
) {
}