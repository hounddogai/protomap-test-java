package com.acme.finance.taxops.nexus.threshold;

/** How screens and exports show a default nexus threshold. */
public record DefaultNexusThresholdView(
        String codeText,
        String label,
        String amount,
        String counterparty,
        String exposure,
        String startsAt,
        String tenorDays,
        String title,
        String statusLabel) {}
