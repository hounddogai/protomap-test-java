package com.acme.finance.closeops.periodclose.agreement;

/** How screens and exports show a pending period close claim. */
public record PendingPeriodCloseClaimView(
        String code,
        String title,
        String exposure,
        String reviewer,
        String entityCode,
        String notes,
        String approvalLimit,
        String statusLabel) {}
