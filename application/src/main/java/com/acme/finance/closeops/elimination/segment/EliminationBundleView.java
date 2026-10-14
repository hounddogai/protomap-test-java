package com.acme.finance.closeops.elimination.segment;

/** How screens and exports show a elimination bundle. */
public record EliminationBundleView(
        String codeText,
        String title,
        String fxRate,
        String exposure,
        String contactEmailText,
        String approvalLimit,
        String score,
        String unit,
        String country,
        String statusLabel) {}
