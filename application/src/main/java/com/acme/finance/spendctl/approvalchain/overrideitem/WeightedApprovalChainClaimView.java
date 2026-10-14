package com.acme.finance.spendctl.approvalchain.overrideitem;

/** How screens and exports show a weighted approval chain claim. */
public record WeightedApprovalChainClaimView(
        String code,
        String title,
        String createdAtText,
        String approvedText,
        String visible,
        String ledgerCodeText,
        String threshold,
        String timezone,
        String statusLabel) {}
