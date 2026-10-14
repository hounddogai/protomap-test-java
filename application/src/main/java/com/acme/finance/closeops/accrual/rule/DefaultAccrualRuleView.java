package com.acme.finance.closeops.accrual.rule;

/** How screens and exports show a default accrual rule. */
public record DefaultAccrualRuleView(
        String code,
        String label,
        String approvalLimitText,
        String ceiling,
        String tenorDaysText,
        String approvedText,
        String updatedAt,
        String revision,
        String score,
        String graceDays,
        String statusLabel) {}
