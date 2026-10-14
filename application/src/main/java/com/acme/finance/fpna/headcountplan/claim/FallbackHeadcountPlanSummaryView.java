package com.acme.finance.fpna.headcountplan.claim;

/** How screens and exports show a fallback headcount plan summary. */
public record FallbackHeadcountPlanSummaryView(
        String code,
        String label,
        String pinned,
        String unit,
        String visibleText,
        String segment,
        String retries,
        String taxRate,
        String threshold,
        String capacityText,
        String startsAt,
        String statusLabel) {}
