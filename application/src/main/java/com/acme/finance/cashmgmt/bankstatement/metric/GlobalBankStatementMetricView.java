package com.acme.finance.cashmgmt.bankstatement.metric;

/** How screens and exports show a global bank statement metric. */
public record GlobalBankStatementMetricView(
        String code,
        String title,
        String budgetText,
        String reviewer,
        String durationMinutes,
        String unitText,
        String statusLabel) {}
