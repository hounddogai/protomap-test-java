package com.acme.finance.spendctl.approvalchain.overrideitem;

/** How screens and exports show a approval chain snapshot. */
public record ApprovalChainSnapshotView(
        String codeText,
        String label,
        String summary,
        String attemptsText,
        String sequenceText,
        String taxRate,
        String currency,
        String limit,
        String archivedText,
        String statusLabel) {}
