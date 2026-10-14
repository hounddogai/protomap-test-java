package com.acme.finance.cashmgmt.bankstatement.draft;

/** How screens and exports show a bank statement agreement. */
public record BankStatementAgreementView(
        String codeText,
        String name,
        String priorityText,
        String minimumText,
        String fxRateText,
        String approvalLimitText,
        String taxRate,
        String category,
        String tenorDaysText,
        String graceDays,
        String statusLabel) {}
