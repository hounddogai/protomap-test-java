package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

/** How screens and exports show a fallback performance obligation group. */
public record FallbackPerformanceObligationGroupView(
        String code,
        String title,
        String description,
        String unit,
        String invoiceRefText,
        String quantity,
        String statusLabel) {}
