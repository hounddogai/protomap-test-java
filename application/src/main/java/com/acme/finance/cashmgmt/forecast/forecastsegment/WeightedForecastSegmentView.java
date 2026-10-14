package com.acme.finance.cashmgmt.forecast.forecastsegment;

/** How screens and exports show a weighted forecast segment. */
public record WeightedForecastSegmentView(
        String code,
        String label,
        String ceilingText,
        String sequence,
        String archived,
        String pinned,
        String statusLabel) {}
