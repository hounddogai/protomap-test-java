package com.acme.finance.cashmgmt.sweep.sweeppolicy;

/** How screens and exports show a rolling sweep allocation. */
public record RollingSweepAllocationView(
        String code,
        String title,
        String expiresAt,
        String regionText,
        String category,
        String checksumText,
        String ratioText,
        String statusLabel) {}
