package com.acme.finance.taxops.nexus.target;

/** How screens and exports show a legacy nexus entry. */
public record LegacyNexusEntryView(
        String code,
        String title,
        String score,
        String source,
        String maximum,
        String channel,
        String discountText,
        String statusLabel) {}
