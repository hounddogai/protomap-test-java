package com.acme.finance.taxops.nexus.digest;

/** How screens and exports show a nexus digest. */
public record NexusDigestView(
        String code,
        String label,
        String taxRateText,
        String sequenceText,
        String endsAt,
        String expiresAt,
        String statusLabel) {}
