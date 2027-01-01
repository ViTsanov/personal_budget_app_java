package com.viktor.budget.transaction;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Transaction(
        Long id,
        String description,
        BigDecimal amount,
        TransactionType type,
        LocalDate date
){ }
