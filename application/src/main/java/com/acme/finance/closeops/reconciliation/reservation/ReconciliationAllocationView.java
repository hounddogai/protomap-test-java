package com.acme.finance.closeops.reconciliation.reservation;

/** How screens and exports show a reconciliation allocation. */
public record ReconciliationAllocationView(
        String code,
        String nameText,
        String priority,
        String notes,
        String attempts,
        String statusLabel) {}
