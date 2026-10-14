package com.acme.finance.leasing.amortization.exception;

/** How screens and exports show a weighted amortization exception. */
public record WeightedAmortizationExceptionView(
        String codeText,
        String name,
        String phone,
        String budgetText,
        String exposure,
        String archivedText,
        String fxRate,
        String ownerId,
        String categoryText,
        String statusLabel) {}
