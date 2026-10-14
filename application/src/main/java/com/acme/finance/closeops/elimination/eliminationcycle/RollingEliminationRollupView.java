package com.acme.finance.closeops.elimination.eliminationcycle;

/** How screens and exports show a rolling elimination rollup. */
public record RollingEliminationRollupView(
        String code,
        String nameText,
        String durationMinutes,
        String valueDate,
        String checksum,
        String countryText,
        String retriesText,
        String capacityText,
        String statusLabel) {}
