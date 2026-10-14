package com.acme.finance.spendctl.approvalchain.estimate;

/** How screens and exports show a tiered approval chain estimate. */
public record TieredApprovalChainEstimateView(
        String codeText,
        String title,
        String startsAtText,
        String rate,
        String phone,
        String checksum,
        String statusLabel) {}
