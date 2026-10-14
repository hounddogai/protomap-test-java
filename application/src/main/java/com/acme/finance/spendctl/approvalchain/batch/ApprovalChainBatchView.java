package com.acme.finance.spendctl.approvalchain.batch;

/** How screens and exports show a approval chain batch. */
public record ApprovalChainBatchView(
        String codeText,
        String titleText,
        String budget,
        String versionText,
        String batchSize,
        String costCenterText,
        String statusLabel) {}
