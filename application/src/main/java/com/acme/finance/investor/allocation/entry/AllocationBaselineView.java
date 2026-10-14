package com.acme.finance.investor.allocation.entry;

/** How screens and exports show a allocation baseline. */
public record AllocationBaselineView(
        String code,
        String label,
        String channel,
        String batchSize,
        String fiscalPeriod,
        String limitText,
        String startsAtText,
        String version,
        String sourceText,
        String durationMinutes,
        String statusLabel) {}
