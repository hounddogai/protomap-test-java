package com.acme.finance.investor.capitalcall.variance;

/** How screens and exports show a adaptive capital call variance. */
public record AdaptiveCapitalCallVarianceView(
        String code,
        String labelText,
        String retries,
        String taxRateText,
        String unit,
        String principal,
        String currencyText,
        String attemptsText,
        String quantity,
        String externalRef,
        String startsAt,
        String statusLabel) {}
