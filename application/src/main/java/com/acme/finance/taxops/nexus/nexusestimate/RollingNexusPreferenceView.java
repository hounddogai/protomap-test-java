package com.acme.finance.taxops.nexus.nexusestimate;

/** How screens and exports show a rolling nexus preference. */
public record RollingNexusPreferenceView(
        String codeText,
        String label,
        String windowDays,
        String quantity,
        String retries,
        String costText,
        String startsAtText,
        String expiresAtText,
        String ledgerCode,
        String entityCode,
        String description,
        String statusLabel) {}
