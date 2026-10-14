package com.acme.finance.leasing.amortization.draft;

/** How screens and exports show a amortization threshold. */
public record AmortizationThresholdView(
        String code,
        String name,
        String quantityText,
        String budget,
        String checksumText,
        String capacity,
        String entityCodeText,
        String statusLabel) {}
