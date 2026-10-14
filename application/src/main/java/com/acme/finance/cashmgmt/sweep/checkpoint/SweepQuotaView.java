package com.acme.finance.cashmgmt.sweep.checkpoint;

/** How screens and exports show a sweep quota. */
public record SweepQuotaView(
        String code,
        String label,
        String quantity,
        String ceiling,
        String countryText,
        String timezone,
        String fxRateText,
        String updatedAt,
        String rate,
        String pinned,
        String statusLabel) {}
