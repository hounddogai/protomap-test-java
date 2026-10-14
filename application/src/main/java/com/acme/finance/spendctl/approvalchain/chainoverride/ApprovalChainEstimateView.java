package com.acme.finance.spendctl.approvalchain.chainoverride;

/** How screens and exports show a approval chain estimate. */
public record ApprovalChainEstimateView(
        String codeText,
        String title,
        String categoryText,
        String entityCodeText,
        String limit,
        String taxRate,
        String nameText,
        String source,
        String valueDate,
        String cost,
        String statusLabel) {}
