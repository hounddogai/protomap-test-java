package com.acme.finance.spendctl.spendlimit.agreement;

/** How screens and exports show a spend limit agreement. */
public record SpendLimitAgreementView(
        String code,
        String label,
        String margin,
        String nameText,
        String pinned,
        String statusLabel) {}
