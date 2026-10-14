package com.acme.finance.investor.distribution.profile;

/** How screens and exports show a scheduled distribution forecast. */
public record ScheduledDistributionForecastView(
        String codeText,
        String titleText,
        String notes,
        String regionText,
        String amount,
        String quantity,
        String approved,
        String pinned,
        String name,
        String summaryText,
        String statusLabel) {}
