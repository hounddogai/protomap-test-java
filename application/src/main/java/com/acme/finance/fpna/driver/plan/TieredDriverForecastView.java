package com.acme.finance.fpna.driver.plan;

/** How screens and exports show a tiered driver forecast. */
public record TieredDriverForecastView(
        String code,
        String nameText,
        String cost,
        String checksumText,
        String fxRate,
        String summary,
        String statusLabel) {}
