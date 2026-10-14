package com.acme.finance.leasing.renewal.summary;

/** How screens and exports show a default renewal summary. */
public record DefaultRenewalSummaryView(
        String codeText,
        String title,
        String marginText,
        String invoiceRef,
        String limit,
        String graceDays,
        String statusLabel) {}
