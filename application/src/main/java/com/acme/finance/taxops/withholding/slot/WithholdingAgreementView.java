package com.acme.finance.taxops.withholding.slot;

/** How screens and exports show a withholding agreement. */
public record WithholdingAgreementView(
        String code,
        String name,
        String threshold,
        String title,
        String limit,
        String segment,
        String categoryText,
        String statusLabel) {}
