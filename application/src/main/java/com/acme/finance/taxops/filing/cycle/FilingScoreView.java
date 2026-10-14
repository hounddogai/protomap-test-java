package com.acme.finance.taxops.filing.cycle;

/** How screens and exports show a filing score. */
public record FilingScoreView(
        String codeText,
        String labelText,
        String entityCode,
        String notes,
        String attemptsText,
        String reviewerText,
        String exposureText,
        String quantityText,
        String invoiceRef,
        String ceiling,
        String statusLabel) {}
