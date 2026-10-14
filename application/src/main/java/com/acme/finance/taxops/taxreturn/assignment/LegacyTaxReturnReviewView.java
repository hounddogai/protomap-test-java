package com.acme.finance.taxops.taxreturn.assignment;

/** How screens and exports show a legacy tax return review. */
public record LegacyTaxReturnReviewView(
        String codeText,
        String label,
        String cost,
        String priority,
        String fiscalPeriodText,
        String description,
        String valueDate,
        String fxRateText,
        String statusLabel) {}
