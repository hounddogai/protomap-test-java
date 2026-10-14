package com.acme.finance.spendctl.receipt.bundle;

/** How screens and exports show a receipt entry. */
public record ReceiptEntryView(
        String codeText,
        String nameText,
        String batchSize,
        String activeText,
        String rate,
        String createdAt,
        String currency,
        String statusLabel) {}
