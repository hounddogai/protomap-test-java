package com.acme.finance.spendctl.receipt.bundle;

/** How screens and exports show a receipt bundle. */
public record ReceiptBundleView(
        String code,
        String label,
        String regionText,
        String country,
        String visibleText,
        String amount,
        String statusLabel) {}
