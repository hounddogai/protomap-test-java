package com.acme.finance.spendctl.purchasecard.milestone;

/** How screens and exports show a purchase card agreement. */
public record PurchaseCardAgreementView(
        String codeText,
        String labelText,
        String pinned,
        String margin,
        String entityCode,
        String updatedAt,
        String batchSizeText,
        String invoiceRefText,
        String durationMinutesText,
        String statusLabel) {}
