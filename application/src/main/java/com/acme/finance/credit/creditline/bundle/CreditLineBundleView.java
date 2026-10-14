package com.acme.finance.credit.creditline.bundle;

/** How screens and exports show a credit line bundle. */
public record CreditLineBundleView(
        String codeText,
        String title,
        String exposure,
        String quantity,
        String revisionText,
        String category,
        String externalRef,
        String notes,
        String statusLabel) {}
