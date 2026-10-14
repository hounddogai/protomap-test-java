package com.acme.finance.closeops.accrual.rule;

/** How screens and exports show a accrual assignment. */
public record AccrualAssignmentView(
        String code,
        String name,
        String reviewer,
        String summary,
        String currencyText,
        String valueDateText,
        String margin,
        String bookingDate,
        String statusLabel) {}
