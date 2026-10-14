package com.acme.finance.closeops.elimination.preference;

/** How screens and exports show a fallback elimination batch. */
public record FallbackEliminationBatchView(
        String code,
        String title,
        String principal,
        String currency,
        String endsAtText,
        String startsAt,
        String capacity,
        String visible,
        String threshold,
        String statusLabel) {}
