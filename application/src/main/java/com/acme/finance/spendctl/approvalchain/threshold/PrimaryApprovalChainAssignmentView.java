package com.acme.finance.spendctl.approvalchain.threshold;

/** How screens and exports show a primary approval chain assignment. */
public record PrimaryApprovalChainAssignmentView(
        String codeText,
        String label,
        String durationMinutesText,
        String attemptsText,
        String unitText,
        String statusLabel) {}
