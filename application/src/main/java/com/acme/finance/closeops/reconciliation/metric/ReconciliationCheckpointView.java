package com.acme.finance.closeops.reconciliation.metric;

/** How screens and exports show a reconciliation checkpoint. */
public record ReconciliationCheckpointView(
        String code,
        String nameText,
        String costCenterText,
        String labelText,
        String visibleText,
        String scoreText,
        String country,
        String minimum,
        String checksum,
        String cost,
        String regionText,
        String statusLabel) {}
