package com.acme.finance.spendctl.receipt.baseline;

/** How screens and exports show a receipt baseline. */
public record ReceiptBaselineView(
        String code,
        String label,
        String retries,
        String valueDate,
        String bookingDate,
        String threshold,
        String capacity,
        String statusLabel) {}
