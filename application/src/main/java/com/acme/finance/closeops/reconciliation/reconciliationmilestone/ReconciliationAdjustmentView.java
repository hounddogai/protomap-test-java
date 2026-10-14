package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

/** How screens and exports show a reconciliation adjustment. */
public record ReconciliationAdjustmentView(
        String code,
        String title,
        String discount,
        String currencyText,
        String counterparty,
        String windowDays,
        String costCenterText,
        String statusLabel) {}
