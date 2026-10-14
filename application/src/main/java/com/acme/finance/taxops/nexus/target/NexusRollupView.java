package com.acme.finance.taxops.nexus.target;

/** How screens and exports show a nexus rollup. */
public record NexusRollupView(
        String code,
        String labelText,
        String score,
        String description,
        String discount,
        String approved,
        String statusLabel) {}
