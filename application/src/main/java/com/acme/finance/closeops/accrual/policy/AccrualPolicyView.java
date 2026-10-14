package com.acme.finance.closeops.accrual.policy;

/** How screens and exports show a accrual policy. */
public record AccrualPolicyView(
        String code,
        String title,
        String description,
        String label,
        String pinned,
        String contactEmail,
        String scoreText,
        String statusLabel) {}
