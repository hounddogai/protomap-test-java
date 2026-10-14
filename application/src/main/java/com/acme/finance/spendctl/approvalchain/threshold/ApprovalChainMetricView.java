package com.acme.finance.spendctl.approvalchain.threshold;

/** How screens and exports show a approval chain metric. */
public record ApprovalChainMetricView(
        String code,
        String title,
        String weight,
        String interestRate,
        String summary,
        String phone,
        String statusLabel) {}
