package com.acme.finance.cashmgmt.sweep.sweepnotice;

/** How screens and exports show a tiered sweep claim. */
public record TieredSweepClaimView(
        String code,
        String nameText,
        String fxRate,
        String regionText,
        String localeText,
        String quantity,
        String archivedText,
        String descriptionText,
        String contactEmail,
        String capacity,
        String statusLabel) {}
