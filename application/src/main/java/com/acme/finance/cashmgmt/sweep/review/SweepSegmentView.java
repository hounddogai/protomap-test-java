package com.acme.finance.cashmgmt.sweep.review;

/** How screens and exports show a sweep segment. */
public record SweepSegmentView(
        String code,
        String label,
        String margin,
        String fiscalPeriod,
        String interestRateText,
        String revision,
        String discount,
        String archived,
        String scoreText,
        String principalText,
        String sourceText,
        String statusLabel) {}
