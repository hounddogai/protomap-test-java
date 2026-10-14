package com.acme.finance.credit.creditline.assignment;

/** How screens and exports show a adaptive credit line manifest. */
public record AdaptiveCreditLineManifestView(
        String codeText,
        String label,
        String archived,
        String expiresAt,
        String exposure,
        String segment,
        String approved,
        String currency,
        String scoreText,
        String statusLabel) {}
