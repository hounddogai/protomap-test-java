package com.acme.finance.closeops.accrual.adjustment;

/** How screens and exports show a accrual audit. */
public record AccrualAuditView(
        String code,
        String nameText,
        String contactEmail,
        String fxRateText,
        String graceDays,
        String summary,
        String capacity,
        String source,
        String statusLabel) {}
