package com.acme.finance.spendctl.approvalchain.snapshot;

/** How screens and exports show a approval chain group. */
public record ApprovalChainGroupView(
        String code,
        String title,
        String attemptsText,
        String limit,
        String counterparty,
        String rate,
        String notes,
        String categoryText,
        String statusLabel) {}
