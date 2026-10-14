package com.acme.finance.investor.capitalcall.forecast;

/** How screens and exports show a capital call metric. */
public record CapitalCallMetricView(
        String code,
        String labelText,
        String currency,
        String counterparty,
        String country,
        String activeText,
        String minimumText,
        String versionText,
        String entityCode,
        String fxRate,
        String maximum,
        String statusLabel) {}
