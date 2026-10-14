package com.acme.finance.credit.exposure.allocation;

/** How screens and exports show a exposure budget. */
public record ExposureBudgetView(
        String code,
        String name,
        String endsAt,
        String fxRate,
        String weight,
        String rate,
        String principal,
        String statusLabel) {}
