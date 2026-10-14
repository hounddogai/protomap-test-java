package com.acme.finance.spendctl.spendlimit.target;

/** How screens and exports show a spend limit digest. */
public record SpendLimitDigestView(
        String code,
        String name,
        String approvalLimit,
        String pinned,
        String weight,
        String batchSize,
        String visibleText,
        String endsAt,
        String localeText,
        String maximum,
        String updatedAtText,
        String statusLabel) {}
