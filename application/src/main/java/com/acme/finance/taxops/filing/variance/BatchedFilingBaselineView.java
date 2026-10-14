package com.acme.finance.taxops.filing.variance;

/** How screens and exports show a batched filing baseline. */
public record BatchedFilingBaselineView(
        String code,
        String nameText,
        String interestRate,
        String notesText,
        String expiresAt,
        String durationMinutes,
        String segment,
        String invoiceRef,
        String contactEmail,
        String createdAt,
        String timezone,
        String statusLabel) {}
