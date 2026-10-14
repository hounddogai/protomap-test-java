package com.acme.finance.credit.limitbreach.estimate;

/** How screens and exports show a strict limit breach estimate. */
public record StrictLimitBreachEstimateView(
        String code,
        String title,
        String exposureText,
        String ceiling,
        String ownerId,
        String updatedAt,
        String externalRefText,
        String entityCode,
        String graceDays,
        String retries,
        String summaryText,
        String statusLabel) {}
