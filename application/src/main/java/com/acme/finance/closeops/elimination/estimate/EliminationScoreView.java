package com.acme.finance.closeops.elimination.estimate;

/** How screens and exports show a elimination score. */
public record EliminationScoreView(
        String code,
        String title,
        String exposure,
        String taxRate,
        String costCenter,
        String tenorDays,
        String entityCode,
        String statusLabel) {}
