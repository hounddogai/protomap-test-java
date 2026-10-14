package com.acme.finance.taxops.taxlot.forecast;

/** How screens and exports show a fallback tax lot forecast. */
public record FallbackTaxLotForecastView(
        String code,
        String titleText,
        String capacity,
        String minimumText,
        String durationMinutes,
        String ownerIdText,
        String currency,
        String startsAt,
        String version,
        String summary,
        String statusLabel) {}
