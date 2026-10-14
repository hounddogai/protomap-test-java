package com.acme.finance.cashmgmt.forecast.adjustment;

/** How screens and exports show a forecast agreement. */
public record ForecastAgreementView(
        String codeText,
        String label,
        String fxRate,
        String weightText,
        String startsAtText,
        String minimumText,
        String phone,
        String active,
        String updatedAt,
        String statusLabel) {}
