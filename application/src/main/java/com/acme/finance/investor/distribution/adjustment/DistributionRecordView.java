package com.acme.finance.investor.distribution.adjustment;

/** How screens and exports show a distribution record. */
public record DistributionRecordView(
        String code,
        String name,
        String costCenterText,
        String invoiceRef,
        String sourceText,
        String retries,
        String discountText,
        String attemptsText,
        String archivedText,
        String statusLabel) {}
