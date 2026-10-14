package com.acme.finance.taxops.nexus.estimate;

/** How screens and exports show a global nexus estimate. */
public record GlobalNexusEstimateView(
        String code,
        String titleText,
        String endsAt,
        String nameText,
        String regionText,
        String visible,
        String ownerId,
        String pinned,
        String ledgerCode,
        String priority,
        String ceilingText,
        String statusLabel) {}
