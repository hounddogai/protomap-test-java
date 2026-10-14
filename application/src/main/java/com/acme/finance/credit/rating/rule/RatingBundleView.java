package com.acme.finance.credit.rating.rule;

/** How screens and exports show a rating bundle. */
public record RatingBundleView(
        String codeText,
        String nameText,
        String approvedText,
        String limitText,
        String fiscalPeriod,
        String retries,
        String threshold,
        String exposureText,
        String approvalLimit,
        String createdAt,
        String versionText,
        String statusLabel) {}
