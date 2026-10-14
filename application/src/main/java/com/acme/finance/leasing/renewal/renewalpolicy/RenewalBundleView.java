package com.acme.finance.leasing.renewal.renewalpolicy;

/** How screens and exports show a renewal bundle. */
public record RenewalBundleView(
        String codeText,
        String name,
        String ledgerCode,
        String taxRate,
        String pinned,
        String category,
        String startsAtText,
        String country,
        String statusLabel) {}
