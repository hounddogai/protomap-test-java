package com.acme.finance.revrec.performanceobligation.mapping;

/** How screens and exports show a strict performance obligation plan. */
public record StrictPerformanceObligationPlanView(
        String code,
        String titleText,
        String amountText,
        String unit,
        String scoreText,
        String fxRate,
        String graceDays,
        String invoiceRef,
        String bookingDateText,
        String statusLabel) {}
