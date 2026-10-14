package com.acme.finance.closeops.reconciliation.estimate;

/** How screens and exports show a reconciliation estimate. */
public record ReconciliationEstimateView(
        String code,
        String label,
        String batchSize,
        String bookingDate,
        String tenorDays,
        String statusLabel) {}
