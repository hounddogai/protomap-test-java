package com.acme.finance.taxops.nexus.digest;

/** How screens and exports show a nexus estimate. */
public record NexusEstimateView(
        String code,
        String label,
        String windowDaysText,
        String category,
        String reviewer,
        String version,
        String locale,
        String statusLabel) {}
