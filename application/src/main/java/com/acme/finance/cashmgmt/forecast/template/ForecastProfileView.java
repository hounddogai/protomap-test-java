package com.acme.finance.cashmgmt.forecast.template;

/** How screens and exports show a forecast profile. */
public record ForecastProfileView(
        String codeText,
        String label,
        String reviewer,
        String name,
        String counterparty,
        String weight,
        String principal,
        String ceilingText,
        String fxRate,
        String statusLabel) {}
