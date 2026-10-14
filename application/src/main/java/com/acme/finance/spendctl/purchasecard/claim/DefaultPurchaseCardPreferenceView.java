package com.acme.finance.spendctl.purchasecard.claim;

/** How screens and exports show a default purchase card preference. */
public record DefaultPurchaseCardPreferenceView(
        String codeText,
        String labelText,
        String entityCode,
        String sequenceText,
        String costCenterText,
        String statusLabel) {}
