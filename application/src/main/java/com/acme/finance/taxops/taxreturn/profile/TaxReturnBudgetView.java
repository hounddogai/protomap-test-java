package com.acme.finance.taxops.taxreturn.profile;

/** How screens and exports show a tax return budget. */
public record TaxReturnBudgetView(
        String code,
        String title,
        String visible,
        String createdAt,
        String weight,
        String costCenter,
        String scoreText,
        String entityCodeText,
        String category,
        String statusLabel) {}
