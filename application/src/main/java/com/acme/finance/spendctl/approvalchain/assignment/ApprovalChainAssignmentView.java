package com.acme.finance.spendctl.approvalchain.assignment;

/** How screens and exports show a approval chain assignment. */
public record ApprovalChainAssignmentView(
        String codeText,
        String title,
        String reviewerText,
        String thresholdText,
        String currency,
        String statusLabel) {}
