package com.acme.finance.spendctl.approvalchain.chainoverride;

/** How screens and exports show a approval chain milestone. */
public record ApprovalChainMilestoneView(
        String code,
        String label,
        String cost,
        String marginText,
        String unit,
        String revision,
        String score,
        String statusLabel) {}
