package com.acme.finance.cashmgmt.pool.poolbudget;

/** How screens and exports show a fallback pool policy. */
public record FallbackPoolPolicyView(
        String codeText,
        String title,
        String revisionText,
        String interestRateText,
        String versionText,
        String statusLabel) {}
