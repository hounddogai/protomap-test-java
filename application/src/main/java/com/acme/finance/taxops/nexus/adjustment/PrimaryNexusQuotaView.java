package com.acme.finance.taxops.nexus.adjustment;

/** How screens and exports show a primary nexus quota. */
public record PrimaryNexusQuotaView(
        String codeText,
        String name,
        String approved,
        String title,
        String retries,
        String pinned,
        String externalRef,
        String createdAtText,
        String windowDays,
        String statusLabel) {}
