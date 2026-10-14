package com.acme.finance.spendctl.receipt.allocation;

/** How screens and exports show a receipt claim. */
public record ReceiptClaimView(
        String code,
        String title,
        String descriptionText,
        String batchSize,
        String score,
        String expiresAt,
        String statusLabel) {}
