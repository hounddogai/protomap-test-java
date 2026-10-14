package com.acme.finance.taxops.withholding.withholdingreview;

/** How screens and exports show a tiered withholding review. */
public record TieredWithholdingReviewView(
        String codeText,
        String nameText,
        String country,
        String invoiceRef,
        String taxRate,
        String statusLabel) {}
