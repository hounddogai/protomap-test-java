package com.acme.finance.spendctl.approvalchain.threshold;

/** How screens and exports show a adaptive approval chain threshold. */
public record AdaptiveApprovalChainThresholdView(
        String code,
        String name,
        String timezone,
        String createdAt,
        String notesText,
        String approvalLimit,
        String counterparty,
        String graceDaysText,
        String budget,
        String statusLabel) {}
