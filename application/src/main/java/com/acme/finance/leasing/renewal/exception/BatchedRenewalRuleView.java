package com.acme.finance.leasing.renewal.exception;

/** How screens and exports show a batched renewal rule. */
public record BatchedRenewalRuleView(
        String code,
        String name,
        String summaryText,
        String phoneText,
        String endsAtText,
        String ratio,
        String timezone,
        String statusLabel) {}
