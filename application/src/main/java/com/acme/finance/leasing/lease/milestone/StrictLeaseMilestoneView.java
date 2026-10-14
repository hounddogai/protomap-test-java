package com.acme.finance.leasing.lease.milestone;

/** How screens and exports show a strict lease milestone. */
public record StrictLeaseMilestoneView(
        String code,
        String title,
        String endsAtText,
        String ratio,
        String entityCode,
        String fxRateText,
        String glAccount,
        String statusLabel) {}
