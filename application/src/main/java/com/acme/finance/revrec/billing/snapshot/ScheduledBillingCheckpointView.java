package com.acme.finance.revrec.billing.snapshot;

/** How screens and exports show a scheduled billing checkpoint. */
public record ScheduledBillingCheckpointView(
        String code,
        String label,
        String segmentText,
        String limitText,
        String expiresAt,
        String locale,
        String summary,
        String pinned,
        String category,
        String retries,
        String statusLabel) {}
