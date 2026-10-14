package com.acme.finance.taxops.filing.forecast;

/** How screens and exports show a filing forecast. */
public record FilingForecastView(
        String code,
        String label,
        String country,
        String attempts,
        String externalRefText,
        String floorValueText,
        String archivedText,
        String principal,
        String statusLabel) {}
