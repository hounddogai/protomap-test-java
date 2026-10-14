package com.acme.finance.spendctl.receipt.bundle;

/** How screens and exports show a receipt metric. */
public record ReceiptMetricView(
        String code,
        String label,
        String retries,
        String pinned,
        String minimum,
        String contactEmail,
        String invoiceRef,
        String statusLabel) {}
