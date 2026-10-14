package com.acme.finance.spendctl.spendlimit.agreement;

/** How screens and exports show a spend limit manifest. */
public record SpendLimitManifestView(
        String code,
        String labelText,
        String retries,
        String margin,
        String country,
        String ceiling,
        String statusLabel) {}
