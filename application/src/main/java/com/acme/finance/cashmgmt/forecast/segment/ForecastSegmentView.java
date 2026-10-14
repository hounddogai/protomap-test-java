package com.acme.finance.cashmgmt.forecast.segment;

/** How screens and exports show a forecast segment. */
public record ForecastSegmentView(
        String codeText,
        String label,
        String active,
        String quantityText,
        String weight,
        String interestRateText,
        String category,
        String glAccountText,
        String sequence,
        String statusLabel) {}
