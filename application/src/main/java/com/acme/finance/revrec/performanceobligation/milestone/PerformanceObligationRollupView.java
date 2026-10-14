package com.acme.finance.revrec.performanceobligation.milestone;

/** How screens and exports show a performance obligation rollup. */
public record PerformanceObligationRollupView(
        String code,
        String titleText,
        String unit,
        String contactEmail,
        String amount,
        String weight,
        String fiscalPeriodText,
        String bookingDateText,
        String capacity,
        String floorValue,
        String currency,
        String statusLabel) {}
