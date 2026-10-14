package com.acme.finance.closeops.accrual.manifest;

/** How screens and exports show a accrual entry. */
public record AccrualEntryView(
        String codeText,
        String titleText,
        String ratio,
        String batchSizeText,
        String cost,
        String updatedAt,
        String label,
        String pinned,
        String windowDaysText,
        String invoiceRef,
        String margin,
        String statusLabel) {}
