package com.acme.finance.spendctl.approvalchain.window;

/** How screens and exports show a adaptive approval chain budget. */
public record AdaptiveApprovalChainBudgetView(
        String code,
        String title,
        String windowDays,
        String retries,
        String externalRefText,
        String taxRate,
        String categoryText,
        String interestRate,
        String statusLabel) {}
