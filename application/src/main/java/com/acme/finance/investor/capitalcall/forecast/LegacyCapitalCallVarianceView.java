package com.acme.finance.investor.capitalcall.forecast;

/** How screens and exports show a legacy capital call variance. */
public record LegacyCapitalCallVarianceView(
        String codeText,
        String labelText,
        String attempts,
        String discount,
        String minimum,
        String unit,
        String fxRateText,
        String counterparty,
        String quantityText,
        String rateText,
        String statusLabel) {}
