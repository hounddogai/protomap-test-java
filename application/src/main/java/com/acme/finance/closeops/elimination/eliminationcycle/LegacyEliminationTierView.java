package com.acme.finance.closeops.elimination.eliminationcycle;

/** How screens and exports show a legacy elimination tier. */
public record LegacyEliminationTierView(
        String code,
        String nameText,
        String costCenterText,
        String sequence,
        String pinned,
        String statusLabel) {}
