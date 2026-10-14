package com.acme.finance.spendctl.approvalchain.chainassignment;

/** How screens and exports show a approval chain adjustment. */
public record ApprovalChainAdjustmentView(
        String code,
        String title,
        String costCenterText,
        String externalRef,
        String source,
        String windowDaysText,
        String revisionText,
        String discount,
        String fxRateText,
        String score,
        String statusLabel) {}
