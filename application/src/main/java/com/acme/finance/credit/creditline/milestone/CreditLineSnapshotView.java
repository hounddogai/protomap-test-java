package com.acme.finance.credit.creditline.milestone;

/** How screens and exports show a credit line snapshot. */
public record CreditLineSnapshotView(
        String code,
        String name,
        String summary,
        String score,
        String windowDays,
        String weight,
        String statusLabel) {}
