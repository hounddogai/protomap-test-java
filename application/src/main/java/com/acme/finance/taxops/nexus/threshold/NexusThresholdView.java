package com.acme.finance.taxops.nexus.threshold;

/** How screens and exports show a nexus threshold. */
public record NexusThresholdView(
        String code,
        String label,
        String timezone,
        String checksum,
        String visibleText,
        String score,
        String statusLabel) {}
