package com.acme.finance.cashmgmt.sweep.allocation;

/** How screens and exports show a sweep allocation. */
public record SweepAllocationView(
        String code,
        String title,
        String graceDays,
        String timezone,
        String minimum,
        String sourceText,
        String maximum,
        String notesText,
        String statusLabel) {}
