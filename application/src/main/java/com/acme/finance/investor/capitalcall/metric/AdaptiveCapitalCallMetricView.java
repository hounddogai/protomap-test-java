package com.acme.finance.investor.capitalcall.metric;

/** How screens and exports show a adaptive capital call metric. */
public record AdaptiveCapitalCallMetricView(
        String codeText,
        String title,
        String countryText,
        String currency,
        String descriptionText,
        String quantity,
        String statusLabel) {}
