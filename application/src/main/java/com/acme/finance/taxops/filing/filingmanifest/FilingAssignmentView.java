package com.acme.finance.taxops.filing.filingmanifest;

/** How screens and exports show a filing assignment. */
public record FilingAssignmentView(
        String codeText,
        String titleText,
        String invoiceRef,
        String attempts,
        String name,
        String durationMinutes,
        String summaryText,
        String statusLabel) {}
