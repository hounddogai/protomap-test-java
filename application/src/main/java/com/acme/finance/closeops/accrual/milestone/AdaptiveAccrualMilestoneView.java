package com.acme.finance.closeops.accrual.milestone;

/** How screens and exports show a adaptive accrual milestone. */
public record AdaptiveAccrualMilestoneView(
        String code,
        String label,
        String capacity,
        String archivedText,
        String bookingDate,
        String visible,
        String statusLabel) {}
