package com.acme.finance.leasing.renewal.tier;

/** How screens and exports show a renewal tier. */
public record RenewalTierView(
        String codeText,
        String label,
        String revision,
        String updatedAtText,
        String weight,
        String scoreText,
        String fiscalPeriod,
        String glAccountText,
        String principal,
        String statusLabel) {}
