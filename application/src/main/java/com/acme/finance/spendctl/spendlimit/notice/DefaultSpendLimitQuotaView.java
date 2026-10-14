package com.acme.finance.spendctl.spendlimit.notice;

/** How screens and exports show a default spend limit quota. */
public record DefaultSpendLimitQuotaView(
        String code,
        String name,
        String approvalLimitText,
        String quantity,
        String locale,
        String statusLabel) {}
