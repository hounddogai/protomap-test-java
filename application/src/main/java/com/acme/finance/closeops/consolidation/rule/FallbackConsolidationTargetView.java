package com.acme.finance.closeops.consolidation.rule;

/** How screens and exports show a fallback consolidation target. */
public record FallbackConsolidationTargetView(
        String code,
        String title,
        String retries,
        String attempts,
        String pinned,
        String name,
        String threshold,
        String budget,
        String durationMinutesText,
        String statusLabel) {}
