package com.acme.finance.leasing.renewal.draft;

/** How screens and exports show a renewal template. */
public record RenewalTemplateView(
        String code,
        String title,
        String glAccountText,
        String sourceText,
        String principalText,
        String country,
        String statusLabel) {}
