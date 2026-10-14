package com.acme.finance.closeops.reconciliation.threshold;

/** How screens and exports show a reconciliation slot. */
public record ReconciliationSlotView(
        String code,
        String title,
        String graceDays,
        String quantityText,
        String contactEmail,
        String threshold,
        String retries,
        String statusLabel) {}
