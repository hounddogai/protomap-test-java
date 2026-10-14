package com.acme.finance.taxops.nexus.schedule;

/** How screens and exports show a nexus batch. */
public record NexusBatchView(
        String codeText,
        String name,
        String exposure,
        String phone,
        String retries,
        String cost,
        String statusLabel) {}
