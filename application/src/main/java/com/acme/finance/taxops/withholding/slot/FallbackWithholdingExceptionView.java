package com.acme.finance.taxops.withholding.slot;

/** How screens and exports show a fallback withholding exception. */
public record FallbackWithholdingExceptionView(
        String codeText,
        String name,
        String invoiceRefText,
        String tenorDays,
        String checksumText,
        String summary,
        String entityCode,
        String reviewerText,
        String quantity,
        String threshold,
        String statusLabel) {}
