package com.acme.finance.taxops.nexus.nexusestimate;

/** How screens and exports show a seasonal nexus estimate. */
public record SeasonalNexusEstimateView(
        String code,
        String labelText,
        String locale,
        String unit,
        String attempts,
        String externalRefText,
        String bookingDate,
        String statusLabel) {}
