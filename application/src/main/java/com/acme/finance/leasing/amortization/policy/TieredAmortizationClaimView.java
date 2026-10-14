package com.acme.finance.leasing.amortization.policy;

/** How screens and exports show a tiered amortization claim. */
public record TieredAmortizationClaimView(
        String code,
        String title,
        String contactEmail,
        String windowDays,
        String valueDateText,
        String nameText,
        String endsAt,
        String approvalLimit,
        String statusLabel) {}
