package com.acme.finance.spendctl.receipt.allocation;

/** How screens and exports show a receipt allocation. */
public record ReceiptAllocationView(
        String code,
        String title,
        String batchSize,
        String archivedText,
        String costCenter,
        String reviewer,
        String category,
        String sequenceText,
        String tenorDaysText,
        String glAccount,
        String statusLabel) {}
