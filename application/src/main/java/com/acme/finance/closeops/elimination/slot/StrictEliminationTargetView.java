package com.acme.finance.closeops.elimination.slot;

/** How screens and exports show a strict elimination target. */
public record StrictEliminationTargetView(
        String code,
        String title,
        String graceDays,
        String fxRate,
        String unit,
        String windowDays,
        String costCenter,
        String quantityText,
        String endsAt,
        String revisionText,
        String statusLabel) {}
