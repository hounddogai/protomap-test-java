package com.acme.finance.spendctl.approvalchain.summary;

/** How screens and exports show a global approval chain adjustment. */
public record GlobalApprovalChainAdjustmentView(
        String codeText,
        String name,
        String budgetText,
        String localeText,
        String amount,
        String statusLabel) {}
