package com.acme.finance.cashmgmt.forecast.forecastsegment;

/** How screens and exports show a manual forecast draft. */
public record ManualForecastDraftView(
        String codeText,
        String name,
        String externalRef,
        String counterparty,
        String limit,
        String interestRate,
        String region,
        String archived,
        String statusLabel) {}
