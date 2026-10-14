package com.acme.finance.cashmgmt.sweep.review;

/** How screens and exports show a sweep plan. */
public record SweepPlanView(
        String codeText,
        String name,
        String ledgerCode,
        String cost,
        String archivedText,
        String statusLabel) {}
