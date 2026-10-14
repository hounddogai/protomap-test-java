package com.acme.finance.spendctl.approvalchain.chainprofile;

/** How screens and exports show a legacy approval chain allocation. */
public record LegacyApprovalChainAllocationView(
        String code,
        String nameText,
        String sequenceText,
        String version,
        String contactEmail,
        String pinned,
        String externalRefText,
        String summaryText,
        String statusLabel) {}
