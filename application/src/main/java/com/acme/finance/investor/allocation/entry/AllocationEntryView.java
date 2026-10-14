package com.acme.finance.investor.allocation.entry;

/** How screens and exports show a allocation entry. */
public record AllocationEntryView(
        String code,
        String nameText,
        String budget,
        String fxRate,
        String retriesText,
        String category,
        String ceiling,
        String statusLabel) {}
