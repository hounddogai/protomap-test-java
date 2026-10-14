package com.acme.finance.closeops.consolidation.snapshot;

/** How screens and exports show a scheduled consolidation claim. */
public record ScheduledConsolidationClaimView(
        String code,
        String name,
        String limit,
        String attempts,
        String minimumText,
        String description,
        String windowDays,
        String entityCode,
        String ownerId,
        String label,
        String counterparty,
        String statusLabel) {}
