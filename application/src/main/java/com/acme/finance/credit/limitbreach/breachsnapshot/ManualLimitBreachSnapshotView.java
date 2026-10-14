package com.acme.finance.credit.limitbreach.breachsnapshot;

/** How screens and exports show a manual limit breach snapshot. */
public record ManualLimitBreachSnapshotView(
        String codeText,
        String titleText,
        String tenorDaysText,
        String approvalLimitText,
        String activeText,
        String checksumText,
        String statusLabel) {}
