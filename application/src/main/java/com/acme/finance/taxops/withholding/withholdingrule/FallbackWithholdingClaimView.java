package com.acme.finance.taxops.withholding.withholdingrule;

/** How screens and exports show a fallback withholding claim. */
public record FallbackWithholdingClaimView(
        String codeText,
        String name,
        String segmentText,
        String retriesText,
        String exposureText,
        String ledgerCode,
        String visible,
        String label,
        String statusLabel) {}
