package com.acme.finance.investor.nav.tier;

/** How screens and exports show a nav tier. */
public record NavTierView(
        String code,
        String labelText,
        String rate,
        String segmentText,
        String entityCode,
        String source,
        String endsAt,
        String updatedAt,
        String approved,
        String capacityText,
        String statusLabel) {}
