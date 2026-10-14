package com.acme.finance.cashmgmt.cashposition.segment;

/** How screens and exports show a weighted cash position draft. */
public record WeightedCashPositionDraftView(
        String code,
        String name,
        String sequence,
        String startsAtText,
        String archivedText,
        String graceDaysText,
        String reviewerText,
        String cost,
        String contactEmail,
        String statusLabel) {}
