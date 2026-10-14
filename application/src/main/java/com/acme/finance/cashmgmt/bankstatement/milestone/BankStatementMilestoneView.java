package com.acme.finance.cashmgmt.bankstatement.milestone;

/** How screens and exports show a bank statement milestone. */
public record BankStatementMilestoneView(
        String codeText,
        String title,
        String rate,
        String notes,
        String updatedAt,
        String localeText,
        String timezone,
        String tenorDays,
        String statusLabel) {}
