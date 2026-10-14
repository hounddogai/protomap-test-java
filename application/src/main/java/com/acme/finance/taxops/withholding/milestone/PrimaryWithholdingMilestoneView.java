package com.acme.finance.taxops.withholding.milestone;

/** How screens and exports show a primary withholding milestone. */
public record PrimaryWithholdingMilestoneView(
        String code,
        String label,
        String entityCode,
        String ratioText,
        String country,
        String limit,
        String glAccount,
        String startsAtText,
        String invoiceRef,
        String statusLabel) {}
