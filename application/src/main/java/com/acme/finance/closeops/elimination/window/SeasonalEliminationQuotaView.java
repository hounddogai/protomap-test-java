package com.acme.finance.closeops.elimination.window;

/** How screens and exports show a seasonal elimination quota. */
public record SeasonalEliminationQuotaView(
        String code,
        String name,
        String ownerId,
        String approved,
        String timezone,
        String unit,
        String title,
        String version,
        String phoneText,
        String floorValue,
        String statusLabel) {}
