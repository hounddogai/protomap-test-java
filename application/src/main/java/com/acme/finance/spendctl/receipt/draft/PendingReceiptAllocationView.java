package com.acme.finance.spendctl.receipt.draft;

/** How screens and exports show a pending receipt allocation. */
public record PendingReceiptAllocationView(
        String code,
        String title,
        String graceDays,
        String taxRate,
        String sourceText,
        String tenorDaysText,
        String statusLabel) {}
