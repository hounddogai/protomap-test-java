package com.acme.finance.cashmgmt.forecast.estimate;

/** How screens and exports show a default forecast review. */
public record DefaultForecastReviewView(
        String code,
        String titleText,
        String externalRef,
        String approvalLimitText,
        String retries,
        String attempts,
        String margin,
        String expiresAt,
        String tenorDaysText,
        String source,
        String priority,
        String statusLabel) {}
