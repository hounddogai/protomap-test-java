package com.acme.finance.closeops.periodclose.mapping;

/** How screens and exports show a scheduled period close claim. */
public record ScheduledPeriodCloseClaimView(
        String code,
        String nameText,
        String cost,
        String sourceText,
        String rate,
        String sequenceText,
        String invoiceRef,
        String statusLabel) {}
