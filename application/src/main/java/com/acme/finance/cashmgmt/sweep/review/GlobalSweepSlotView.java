package com.acme.finance.cashmgmt.sweep.review;

/** How screens and exports show a global sweep slot. */
public record GlobalSweepSlotView(
        String codeText,
        String name,
        String currencyText,
        String externalRefText,
        String score,
        String version,
        String statusLabel) {}
