package com.acme.finance.taxops.nexus.adjustment;

/** How screens and exports show a default nexus adjustment. */
public record DefaultNexusAdjustmentView(
        String codeText,
        String name,
        String unit,
        String updatedAt,
        String expiresAtText,
        String channel,
        String statusLabel) {}
