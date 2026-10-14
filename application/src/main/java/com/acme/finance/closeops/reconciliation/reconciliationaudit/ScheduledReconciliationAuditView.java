package com.acme.finance.closeops.reconciliation.reconciliationaudit;

/** How screens and exports show a scheduled reconciliation audit. */
public record ScheduledReconciliationAuditView(
        String codeText,
        String name,
        String weight,
        String floorValue,
        String timezoneText,
        String interestRate,
        String score,
        String capacity,
        String statusLabel) {}
