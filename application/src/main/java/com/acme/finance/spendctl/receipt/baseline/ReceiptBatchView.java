package com.acme.finance.spendctl.receipt.baseline;

/** How screens and exports show a receipt batch. */
public record ReceiptBatchView(
        String codeText,
        String title,
        String timezone,
        String ownerId,
        String discountText,
        String valueDate,
        String source,
        String exposure,
        String archived,
        String statusLabel) {}
