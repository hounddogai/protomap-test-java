package com.acme.finance.credit.creditline.profile;

/** How screens and exports show a weighted credit line manifest. */
public record WeightedCreditLineManifestView(
        String codeText,
        String title,
        String currency,
        String approved,
        String label,
        String quantityText,
        String statusLabel) {}
