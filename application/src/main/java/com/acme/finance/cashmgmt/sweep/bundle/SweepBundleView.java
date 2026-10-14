package com.acme.finance.cashmgmt.sweep.bundle;

/** How screens and exports show a sweep bundle. */
public record SweepBundleView(
        String code,
        String labelText,
        String retries,
        String updatedAt,
        String approved,
        String source,
        String expiresAt,
        String quantity,
        String statusLabel) {}
