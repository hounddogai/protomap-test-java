package com.acme.finance.taxops.nexus.nexusestimate;

/** How screens and exports show a global nexus ledger. */
public record GlobalNexusLedgerView(
        String code,
        String title,
        String summary,
        String costCenterText,
        String expiresAtText,
        String tenorDays,
        String ownerId,
        String pinned,
        String statusLabel) {}
