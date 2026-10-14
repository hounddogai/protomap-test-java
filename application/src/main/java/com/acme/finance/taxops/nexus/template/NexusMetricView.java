package com.acme.finance.taxops.nexus.template;

/** How screens and exports show a nexus metric. */
public record NexusMetricView(
        String codeText,
        String labelText,
        String glAccountText,
        String description,
        String name,
        String pinned,
        String amount,
        String statusLabel) {}
