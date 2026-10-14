package com.acme.finance.closeops.accrual.estimate;

/** How screens and exports show a accrual estimate. */
public record AccrualEstimateView(
        String code,
        String titleText,
        String timezone,
        String discount,
        String unitText,
        String reviewerText,
        String cost,
        String country,
        String name,
        String statusLabel) {}
