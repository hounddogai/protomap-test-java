package com.acme.finance.spendctl.receipt.quota;

/** How screens and exports show a receipt tier. */
public record ReceiptTierView(
        String codeText,
        String label,
        String tenorDays,
        String attempts,
        String amountText,
        String notesText,
        String pinned,
        String budgetText,
        String versionText,
        String approvalLimit,
        String statusLabel) {}
