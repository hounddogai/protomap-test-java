package com.acme.finance.cashmgmt.sweep.overrideitem;

/** How screens and exports show a sweep override. */
public record SweepOverrideView(
        String code,
        String titleText,
        String ownerId,
        String threshold,
        String fxRate,
        String statusLabel) {}
