package com.acme.finance.closeops.periodclose.closeallocation;

/** How screens and exports show a strict period close milestone. */
public record StrictPeriodCloseMilestoneView(
        String codeText,
        String label,
        String createdAt,
        String glAccountText,
        String taxRate,
        String statusLabel) {}
