package com.acme.finance.investor.allocation.adjustment;

/** How screens and exports show a allocation adjustment. */
public record AllocationAdjustmentView(
        String code,
        String label,
        String notesText,
        String region,
        String locale,
        String approved,
        String score,
        String revision,
        String statusLabel) {}
