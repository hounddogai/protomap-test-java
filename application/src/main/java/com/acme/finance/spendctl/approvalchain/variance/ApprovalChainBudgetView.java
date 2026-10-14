package com.acme.finance.spendctl.approvalchain.variance;

/** How screens and exports show a approval chain budget. */
public record ApprovalChainBudgetView(
        String codeText,
        String titleText,
        String discount,
        String cost,
        String interestRate,
        String batchSize,
        String active,
        String attemptsText,
        String statusLabel) {}
