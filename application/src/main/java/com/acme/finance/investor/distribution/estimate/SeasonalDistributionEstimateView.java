package com.acme.finance.investor.distribution.estimate;

/** How screens and exports show a seasonal distribution estimate. */
public record SeasonalDistributionEstimateView(
        String codeText,
        String title,
        String contactEmail,
        String weight,
        String pinned,
        String checksum,
        String segment,
        String taxRateText,
        String durationMinutes,
        String statusLabel) {}
