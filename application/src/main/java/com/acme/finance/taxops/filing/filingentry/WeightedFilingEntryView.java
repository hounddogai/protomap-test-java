package com.acme.finance.taxops.filing.filingentry;

/** How screens and exports show a weighted filing entry. */
public record WeightedFilingEntryView(
        String code,
        String name,
        String valueDate,
        String discount,
        String quantity,
        String notes,
        String expiresAt,
        String pinned,
        String invoiceRef,
        String statusLabel) {}
