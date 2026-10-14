package com.acme.finance.taxops.nexus.checkpoint;

/** How screens and exports show a tiered nexus estimate. */
public record TieredNexusEstimateView(
        String code,
        String name,
        String approved,
        String entityCode,
        String approvalLimit,
        String attempts,
        String windowDays,
        String segment,
        String ownerIdText,
        String costText,
        String interestRateText,
        String statusLabel) {}
