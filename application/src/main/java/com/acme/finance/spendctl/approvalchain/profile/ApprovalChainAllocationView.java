package com.acme.finance.spendctl.approvalchain.profile;

/** How screens and exports show a approval chain allocation. */
public record ApprovalChainAllocationView(
        String codeText,
        String titleText,
        String taxRate,
        String batchSize,
        String description,
        String budget,
        String phone,
        String invoiceRef,
        String statusLabel) {}
