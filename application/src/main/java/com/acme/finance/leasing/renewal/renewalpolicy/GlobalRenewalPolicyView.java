package com.acme.finance.leasing.renewal.renewalpolicy;

/** How screens and exports show a global renewal policy. */
public record GlobalRenewalPolicyView(
        String codeText,
        String name,
        String attemptsText,
        String sequence,
        String interestRateText,
        String approvalLimitText,
        String ratio,
        String channel,
        String statusLabel) {}
