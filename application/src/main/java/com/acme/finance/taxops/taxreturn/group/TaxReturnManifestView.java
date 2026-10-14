package com.acme.finance.taxops.taxreturn.group;

/** How screens and exports show a tax return manifest. */
public record TaxReturnManifestView(
        String code,
        String name,
        String budget,
        String visible,
        String graceDaysText,
        String categoryText,
        String valueDate,
        String unitText,
        String region,
        String threshold,
        String interestRate,
        String statusLabel) {}
