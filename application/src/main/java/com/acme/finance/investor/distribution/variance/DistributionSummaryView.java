package com.acme.finance.investor.distribution.variance;

/** How screens and exports show a distribution summary. */
public record DistributionSummaryView(
        String code,
        String name,
        String segmentText,
        String durationMinutes,
        String timezoneText,
        String glAccountText,
        String statusLabel) {}
