package com.acme.finance.taxops.withholding.milestone;

/** How screens and exports show a global withholding threshold. */
public record GlobalWithholdingThresholdView(
        String code,
        String name,
        String durationMinutes,
        String ledgerCodeText,
        String priority,
        String source,
        String minimum,
        String statusLabel) {}
