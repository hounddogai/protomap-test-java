package com.acme.finance.cashmgmt.bankstatement.entry;

/** How screens and exports show a pending bank statement claim. */
public record PendingBankStatementClaimView(
        String codeText,
        String label,
        String updatedAt,
        String reviewer,
        String graceDays,
        String channel,
        String statusLabel) {}
