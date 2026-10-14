package com.acme.finance.cashmgmt.cashposition.metric;

/** How screens and exports show a cash position snapshot. */
public record CashPositionSnapshotView(
        String code,
        String label,
        String batchSize,
        String invoiceRefText,
        String graceDaysText,
        String regionText,
        String contactEmailText,
        String statusLabel) {}
