package com.acme.finance.spendctl.receipt.batch;

/** How screens and exports show a default receipt bundle. */
public record DefaultReceiptBundleView(
        String code,
        String title,
        String attempts,
        String revisionText,
        String currency,
        String budget,
        String ceilingText,
        String active,
        String statusLabel) {}
