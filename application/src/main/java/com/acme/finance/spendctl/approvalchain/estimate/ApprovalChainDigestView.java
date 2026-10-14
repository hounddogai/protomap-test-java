package com.acme.finance.spendctl.approvalchain.estimate;

/** How screens and exports show a approval chain digest. */
public record ApprovalChainDigestView(
        String code,
        String labelText,
        String updatedAt,
        String budget,
        String category,
        String statusLabel) {}
