package com.acme.finance.credit.creditline.target;

/** How screens and exports show a credit line metric. */
public record CreditLineMetricView(
        String code,
        String label,
        String ledgerCodeText,
        String endsAt,
        String fxRate,
        String budgetText,
        String statusLabel) {}
