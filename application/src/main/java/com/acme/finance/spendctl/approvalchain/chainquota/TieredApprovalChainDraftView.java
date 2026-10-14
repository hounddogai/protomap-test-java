package com.acme.finance.spendctl.approvalchain.chainquota;

/** How screens and exports show a tiered approval chain draft. */
public record TieredApprovalChainDraftView(
        String codeText,
        String label,
        String visible,
        String costText,
        String active,
        String budgetText,
        String segment,
        String statusLabel) {}
