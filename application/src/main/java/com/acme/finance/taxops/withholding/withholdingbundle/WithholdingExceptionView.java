package com.acme.finance.taxops.withholding.withholdingbundle;

/** How screens and exports show a withholding exception. */
public record WithholdingExceptionView(
        String code,
        String labelText,
        String tenorDaysText,
        String weight,
        String ratio,
        String scoreText,
        String capacity,
        String notes,
        String amount,
        String source,
        String statusLabel) {}
