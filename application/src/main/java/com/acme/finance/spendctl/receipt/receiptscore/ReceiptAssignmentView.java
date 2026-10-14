package com.acme.finance.spendctl.receipt.receiptscore;

/** How screens and exports show a receipt assignment. */
public record ReceiptAssignmentView(
        String code,
        String title,
        String maximum,
        String weight,
        String updatedAt,
        String ownerId,
        String statusLabel) {}
