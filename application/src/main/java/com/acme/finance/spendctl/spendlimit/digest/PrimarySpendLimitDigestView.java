package com.acme.finance.spendctl.spendlimit.digest;

/** How screens and exports show a primary spend limit digest. */
public record PrimarySpendLimitDigestView(
        String codeText,
        String name,
        String reviewerText,
        String archived,
        String rate,
        String limit,
        String ceiling,
        String statusLabel) {}
