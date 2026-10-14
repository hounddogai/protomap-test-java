package com.acme.finance.investor.nav.slot;

/** How screens and exports show a seasonal nav group. */
public record SeasonalNavGroupView(
        String code,
        String title,
        String revisionText,
        String durationMinutes,
        String limit,
        String floorValue,
        String descriptionText,
        String interestRate,
        String source,
        String externalRef,
        String statusLabel) {}
