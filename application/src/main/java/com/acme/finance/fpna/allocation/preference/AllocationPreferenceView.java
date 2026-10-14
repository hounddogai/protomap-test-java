package com.acme.finance.fpna.allocation.preference;

/** How screens and exports show a allocation preference. */
public record AllocationPreferenceView(
        String codeText,
        String label,
        String costText,
        String counterparty,
        String ratio,
        String name,
        String version,
        String priority,
        String channel,
        String minimum,
        String statusLabel) {}
