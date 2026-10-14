package com.acme.finance.taxops.withholding.review;

/** How screens and exports show a withholding window. */
public record WithholdingWindowView(
        String codeText,
        String title,
        String checksum,
        String taxRateText,
        String principal,
        String quantity,
        String archivedText,
        String currencyText,
        String costCenter,
        String statusLabel) {}
