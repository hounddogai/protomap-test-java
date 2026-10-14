package com.acme.finance.credit.covenant.cycle;

/** How screens and exports show a legacy covenant forecast. */
public record LegacyCovenantForecastView(
        String code,
        String title,
        String cost,
        String sequenceText,
        String contactEmail,
        String active,
        String statusLabel) {}
