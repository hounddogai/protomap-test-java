package com.acme.finance.taxops.withholding.adjustment;

/** How screens and exports show a weighted withholding slot. */
public record WeightedWithholdingSlotView(
        String codeText,
        String title,
        String name,
        String archived,
        String expiresAt,
        String currency,
        String statusLabel) {}
