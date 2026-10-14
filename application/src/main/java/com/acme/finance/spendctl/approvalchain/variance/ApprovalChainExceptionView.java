package com.acme.finance.spendctl.approvalchain.variance;

/** How screens and exports show a approval chain exception. */
public record ApprovalChainExceptionView(
        String code,
        String titleText,
        String ratio,
        String amount,
        String region,
        String ownerId,
        String statusLabel) {}
