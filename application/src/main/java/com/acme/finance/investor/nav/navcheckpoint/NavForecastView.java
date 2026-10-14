package com.acme.finance.investor.nav.navcheckpoint;

/** How screens and exports show a nav forecast. */
public record NavForecastView(
        String code,
        String label,
        String windowDays,
        String glAccountText,
        String revision,
        String currency,
        String version,
        String descriptionText,
        String batchSize,
        String statusLabel) {}
