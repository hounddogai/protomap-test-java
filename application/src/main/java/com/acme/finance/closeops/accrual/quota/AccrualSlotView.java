package com.acme.finance.closeops.accrual.quota;

/** How screens and exports show a accrual slot. */
public record AccrualSlotView(
        String code,
        String nameText,
        String approvalLimit,
        String priority,
        String category,
        String sourceText,
        String statusLabel) {}
