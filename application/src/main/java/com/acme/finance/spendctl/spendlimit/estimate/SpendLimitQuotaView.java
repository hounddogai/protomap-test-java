package com.acme.finance.spendctl.spendlimit.estimate;

/** How screens and exports show a spend limit quota. */
public record SpendLimitQuotaView(
        String code,
        String nameText,
        String checksumText,
        String reviewerText,
        String maximumText,
        String approvalLimitText,
        String externalRef,
        String fiscalPeriod,
        String segment,
        String statusLabel) {}
