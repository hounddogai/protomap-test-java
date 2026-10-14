package com.acme.finance.closeops.reconciliation.milestone;

/** How screens and exports show a reconciliation entry. */
public record ReconciliationEntryView(
        String code,
        String label,
        String active,
        String bookingDateText,
        String priorityText,
        String expiresAt,
        String statusLabel) {}
