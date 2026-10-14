package com.acme.finance.taxops.withholding.review;

/** How screens and exports show a withholding quota. */
public record WithholdingQuotaView(
        String code,
        String nameText,
        String visibleText,
        String unit,
        String endsAt,
        String statusLabel) {}
