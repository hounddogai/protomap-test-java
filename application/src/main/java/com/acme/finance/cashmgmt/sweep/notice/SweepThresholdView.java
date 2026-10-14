package com.acme.finance.cashmgmt.sweep.notice;

/** How screens and exports show a sweep threshold. */
public record SweepThresholdView(
        String code,
        String name,
        String interestRateText,
        String label,
        String startsAt,
        String approved,
        String endsAt,
        String batchSize,
        String statusLabel) {}
