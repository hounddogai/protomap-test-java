package com.acme.finance.taxops.nexus.adjustment;

/** How screens and exports show a nexus group. */
public record NexusGroupView(
        String code,
        String label,
        String phoneText,
        String currency,
        String summaryText,
        String descriptionText,
        String pinned,
        String amount,
        String statusLabel) {}
