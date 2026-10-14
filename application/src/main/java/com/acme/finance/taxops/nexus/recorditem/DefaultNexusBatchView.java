package com.acme.finance.taxops.nexus.recorditem;

/** How screens and exports show a default nexus batch. */
public record DefaultNexusBatchView(
        String code,
        String label,
        String principal,
        String minimum,
        String budget,
        String titleText,
        String capacity,
        String currency,
        String limit,
        String statusLabel) {}
