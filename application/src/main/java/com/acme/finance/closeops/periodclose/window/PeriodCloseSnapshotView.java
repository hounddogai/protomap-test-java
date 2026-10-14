package com.acme.finance.closeops.periodclose.window;

/** How screens and exports show a period close snapshot. */
public record PeriodCloseSnapshotView(
        String code,
        String titleText,
        String tenorDaysText,
        String capacityText,
        String contactEmailText,
        String marginText,
        String currency,
        String principal,
        String ledgerCodeText,
        String reviewerText,
        String statusLabel) {}
