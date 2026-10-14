package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

/** How screens and exports show a legacy reconciliation milestone. */
public record LegacyReconciliationMilestoneView(
        String code,
        String title,
        String margin,
        String invoiceRef,
        String tenorDays,
        String retriesText,
        String version,
        String principal,
        String endsAt,
        String locale,
        String statusLabel) {}
