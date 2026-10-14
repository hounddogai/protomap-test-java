package com.acme.finance.revrec.billing.window;

/** How screens and exports show a billing window. */
public record BillingWindowView(
        String code,
        String title,
        String entityCode,
        String notesText,
        String interestRate,
        String statusLabel) {}
