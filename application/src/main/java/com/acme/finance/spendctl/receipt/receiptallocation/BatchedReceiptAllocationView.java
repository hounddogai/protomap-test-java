package com.acme.finance.spendctl.receipt.receiptallocation;

/** How screens and exports show a batched receipt allocation. */
public record BatchedReceiptAllocationView(
        String codeText,
        String nameText,
        String retries,
        String source,
        String valueDate,
        String weight,
        String costCenter,
        String tenorDays,
        String invoiceRefText,
        String label,
        String summaryText,
        String statusLabel) {}
