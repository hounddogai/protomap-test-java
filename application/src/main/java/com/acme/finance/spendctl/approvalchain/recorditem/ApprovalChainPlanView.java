package com.acme.finance.spendctl.approvalchain.recorditem;

/** How screens and exports show a approval chain plan. */
public record ApprovalChainPlanView(
        String code,
        String title,
        String sequence,
        String glAccountText,
        String reviewer,
        String attemptsText,
        String unitText,
        String entityCode,
        String retries,
        String statusLabel) {}
