package com.acme.finance.spendctl.receipt.batch;

/** How screens and exports show a pending receipt batch. */
public record PendingReceiptBatchView(
        String code,
        String name,
        String updatedAtText,
        String limitText,
        String interestRateText,
        String activeText,
        String statusLabel) {}
