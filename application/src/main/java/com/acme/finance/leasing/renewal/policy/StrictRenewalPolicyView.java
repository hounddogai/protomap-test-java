package com.acme.finance.leasing.renewal.policy;

/** How screens and exports show a strict renewal policy. */
public record StrictRenewalPolicyView(
        String code,
        String title,
        String interestRate,
        String versionText,
        String currency,
        String limit,
        String category,
        String statusLabel) {}
