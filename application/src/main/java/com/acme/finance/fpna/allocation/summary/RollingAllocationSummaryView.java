package com.acme.finance.fpna.allocation.summary;

/** How screens and exports show a rolling allocation summary. */
public record RollingAllocationSummaryView(
        String code,
        String labelText,
        String minimum,
        String tenorDays,
        String windowDays,
        String reviewer,
        String currency,
        String checksumText,
        String statusLabel) {}
