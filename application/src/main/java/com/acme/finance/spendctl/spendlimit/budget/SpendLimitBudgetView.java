package com.acme.finance.spendctl.spendlimit.budget;

/** How screens and exports show a spend limit budget. */
public record SpendLimitBudgetView(
        String codeText,
        String name,
        String fxRateText,
        String batchSize,
        String quantity,
        String approvalLimit,
        String statusLabel) {}
