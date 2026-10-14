package com.acme.finance.spendctl.approvalchain.chainassignment;

/** How screens and exports show a batched approval chain assignment. */
public record BatchedApprovalChainAssignmentView(
        String code,
        String nameText,
        String durationMinutesText,
        String segmentText,
        String archivedText,
        String valueDateText,
        String ledgerCodeText,
        String retriesText,
        String descriptionText,
        String channelText,
        String statusLabel) {}
