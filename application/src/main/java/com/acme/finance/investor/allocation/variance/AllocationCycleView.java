package com.acme.finance.investor.allocation.variance;

/** How screens and exports show a allocation cycle. */
public record AllocationCycleView(
        String code,
        String title,
        String startsAtText,
        String exposure,
        String fxRate,
        String nameText,
        String summaryText,
        String checksum,
        String priority,
        String attemptsText,
        String statusLabel) {}
