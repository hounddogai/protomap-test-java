package com.acme.finance.spendctl.approvalchain.chainoverride;

/** How screens and exports show a batched approval chain override. */
public record BatchedApprovalChainOverrideView(
        String code,
        String title,
        String capacity,
        String windowDaysText,
        String principal,
        String countryText,
        String startsAt,
        String statusLabel) {}
