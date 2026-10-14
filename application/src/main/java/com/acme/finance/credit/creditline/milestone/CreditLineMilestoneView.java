package com.acme.finance.credit.creditline.milestone;

/** How screens and exports show a credit line milestone. */
public record CreditLineMilestoneView(
        String code,
        String nameText,
        String approvalLimit,
        String countryText,
        String versionText,
        String statusLabel) {}
