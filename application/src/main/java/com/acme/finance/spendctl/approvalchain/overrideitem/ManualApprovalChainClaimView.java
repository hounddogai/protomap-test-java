package com.acme.finance.spendctl.approvalchain.overrideitem;

/** How screens and exports show a manual approval chain claim. */
public record ManualApprovalChainClaimView(
        String codeText,
        String nameText,
        String locale,
        String startsAt,
        String description,
        String version,
        String ceiling,
        String statusLabel) {}
