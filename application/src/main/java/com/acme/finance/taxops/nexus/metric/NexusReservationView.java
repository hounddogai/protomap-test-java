package com.acme.finance.taxops.nexus.metric;

/** How screens and exports show a nexus reservation. */
public record NexusReservationView(
        String codeText,
        String label,
        String createdAt,
        String unit,
        String locale,
        String regionText,
        String retries,
        String threshold,
        String channel,
        String updatedAt,
        String cost,
        String statusLabel) {}
