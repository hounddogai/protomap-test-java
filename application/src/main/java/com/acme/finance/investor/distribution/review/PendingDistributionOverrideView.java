package com.acme.finance.investor.distribution.review;

/** How screens and exports show a pending distribution override. */
public record PendingDistributionOverrideView(
        String code,
        String name,
        String fxRateText,
        String priority,
        String statusLabel) {}
