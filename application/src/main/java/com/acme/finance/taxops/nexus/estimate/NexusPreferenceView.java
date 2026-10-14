package com.acme.finance.taxops.nexus.estimate;

/** How screens and exports show a nexus preference. */
public record NexusPreferenceView(
        String code,
        String label,
        String quantity,
        String archived,
        String thresholdText,
        String revision,
        String discountText,
        String startsAt,
        String name,
        String updatedAt,
        String statusLabel) {}
