package com.acme.finance.investor.nav.checkpoint;

/** How screens and exports show a nav checkpoint. */
public record NavCheckpointView(
        String code,
        String label,
        String valueDate,
        String capacity,
        String score,
        String statusLabel) {}
