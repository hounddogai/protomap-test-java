package com.acme.finance.closeops.elimination.draft;

/** How screens and exports show a elimination record. */
public record EliminationRecordView(
        String code,
        String titleText,
        String floorValue,
        String interestRate,
        String limit,
        String unit,
        String statusLabel) {}
