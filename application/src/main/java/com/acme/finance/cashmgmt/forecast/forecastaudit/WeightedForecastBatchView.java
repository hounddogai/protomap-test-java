package com.acme.finance.cashmgmt.forecast.forecastaudit;

/** How screens and exports show a weighted forecast batch. */
public record WeightedForecastBatchView(
        String codeText,
        String titleText,
        String startsAt,
        String approved,
        String createdAtText,
        String channelText,
        String statusLabel) {}
