package com.acme.finance.taxops.nexus.nexusdigest;

/** How screens and exports show a capped nexus window. */
public record CappedNexusWindowView(
        String code,
        String name,
        String region,
        String priority,
        String phone,
        String externalRef,
        String statusLabel) {}
