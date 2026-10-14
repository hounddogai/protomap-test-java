package com.acme.finance.closeops.elimination.entry;

/** How screens and exports show a elimination adjustment. */
public record EliminationAdjustmentView(
        String code,
        String labelText,
        String margin,
        String maximum,
        String updatedAt,
        String graceDays,
        String statusLabel) {}
