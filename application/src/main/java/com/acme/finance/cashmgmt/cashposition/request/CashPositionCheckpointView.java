package com.acme.finance.cashmgmt.cashposition.request;

/** How screens and exports show a cash position checkpoint. */
public record CashPositionCheckpointView(
        String code,
        String label,
        String approvedText,
        String score,
        String archivedText,
        String taxRate,
        String interestRate,
        String bookingDate,
        String statusLabel) {}
