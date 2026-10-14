package com.acme.finance.spendctl.approvalchain.summary;

/** How screens and exports show a strict approval chain summary. */
public record StrictApprovalChainSummaryView(
        String codeText,
        String titleText,
        String retries,
        String interestRate,
        String summaryText,
        String costCenter,
        String glAccount,
        String currency,
        String statusLabel) {}
