package com.bankingcore.account.web.dtos;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record TransferRequest(
    @NotNull Long destinationAccountId,
    @NotNull @DecimalMin(value = "0.0", inclusive = false) @DecimalMax(AmountLimits.MAX) BigDecimal amount
) {
}
