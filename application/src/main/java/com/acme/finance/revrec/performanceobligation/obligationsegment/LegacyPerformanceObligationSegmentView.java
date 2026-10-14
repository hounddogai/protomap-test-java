package com.acme.finance.revrec.performanceobligation.obligationsegment;

/** How screens and exports show a legacy performance obligation segment. */
public record LegacyPerformanceObligationSegmentView(
        String code,
        String title,
        String ownerId,
        String amountText,
        String minimum,
        String sequence,
        String contactEmail,
        String fiscalPeriod,
        String endsAt,
        String weightText,
        String description,
        String statusLabel) {}
