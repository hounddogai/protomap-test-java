package com.acme.finance.spendctl.approvalchain.assignment;

/** How screens and exports show a approval chain summary. */
public record ApprovalChainSummaryView(
        String codeText,
        String label,
        String contactEmail,
        String currency,
        String updatedAtText,
        String quantity,
        String ownerId,
        String sequence,
        String statusLabel) {}
