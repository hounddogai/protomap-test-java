package com.acme.finance.credit.covenant.claim;

/** How screens and exports show a covenant bundle. */
public record CovenantBundleView(
        String code,
        String name,
        String summaryText,
        String phoneText,
        String score,
        String statusLabel) {}
