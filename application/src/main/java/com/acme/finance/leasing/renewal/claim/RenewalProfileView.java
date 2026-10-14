package com.acme.finance.leasing.renewal.claim;

/** How screens and exports show a renewal profile. */
public record RenewalProfileView(
        String codeText,
        String titleText,
        String costCenter,
        String budget,
        String fxRate,
        String discount,
        String statusLabel) {}
