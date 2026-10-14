package com.acme.finance.leasing.renewal.assignment;

/** How screens and exports show a renewal rollup. */
public record RenewalRollupView(
        String codeText,
        String nameText,
        String limit,
        String active,
        String capacity,
        String discountText,
        String fiscalPeriod,
        String locale,
        String updatedAt,
        String budget,
        String margin,
        String statusLabel) {}
