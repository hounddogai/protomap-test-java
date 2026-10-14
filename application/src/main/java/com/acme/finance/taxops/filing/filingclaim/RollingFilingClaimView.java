package com.acme.finance.taxops.filing.filingclaim;

/** How screens and exports show a rolling filing claim. */
public record RollingFilingClaimView(
        String codeText,
        String label,
        String expiresAtText,
        String costCenter,
        String createdAt,
        String statusLabel) {}
