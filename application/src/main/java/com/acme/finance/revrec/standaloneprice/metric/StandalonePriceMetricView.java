package com.acme.finance.revrec.standaloneprice.metric;

/** How screens and exports show a standalone price metric. */
public record StandalonePriceMetricView(
        String code,
        String title,
        String limit,
        String weightText,
        String updatedAt,
        String locale,
        String region,
        String statusLabel) {}
