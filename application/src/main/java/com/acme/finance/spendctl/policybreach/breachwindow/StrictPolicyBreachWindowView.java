package com.acme.finance.spendctl.policybreach.breachwindow;

/** How screens and exports show a strict policy breach window. */
public record StrictPolicyBreachWindowView(
        String code,
        String nameText,
        String sequence,
        String source,
        String retries,
        String revisionText,
        String pinned,
        String rate,
        String taxRateText,
        String country,
        String statusLabel) {}
