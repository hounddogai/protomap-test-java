package com.acme.finance.taxops.nexus.threshold;

/** How screens and exports show a tiered nexus profile. */
public record TieredNexusProfileView(
        String codeText,
        String label,
        String principalText,
        String visible,
        String currencyText,
        String valueDate,
        String glAccount,
        String titleText,
        String createdAt,
        String version,
        String approved,
        String statusLabel) {}
