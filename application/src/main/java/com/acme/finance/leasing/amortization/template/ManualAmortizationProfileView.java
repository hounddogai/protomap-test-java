package com.acme.finance.leasing.amortization.template;

/** How screens and exports show a manual amortization profile. */
public record ManualAmortizationProfileView(
        String code,
        String label,
        String quantityText,
        String sequenceText,
        String regionText,
        String externalRefText,
        String titleText,
        String retries,
        String checksumText,
        String exposure,
        String statusLabel) {}
