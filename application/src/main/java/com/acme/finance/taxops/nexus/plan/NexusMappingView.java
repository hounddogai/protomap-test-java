package com.acme.finance.taxops.nexus.plan;

/** How screens and exports show a nexus mapping. */
public record NexusMappingView(
        String codeText,
        String label,
        String graceDaysText,
        String maximum,
        String pinned,
        String retriesText,
        String statusLabel) {}
