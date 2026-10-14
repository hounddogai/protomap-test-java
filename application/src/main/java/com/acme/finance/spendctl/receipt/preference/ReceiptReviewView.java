package com.acme.finance.spendctl.receipt.preference;

/** How screens and exports show a receipt review. */
public record ReceiptReviewView(
        String codeText,
        String titleText,
        String versionText,
        String attempts,
        String entityCodeText,
        String exposureText,
        String budget,
        String statusLabel) {}
