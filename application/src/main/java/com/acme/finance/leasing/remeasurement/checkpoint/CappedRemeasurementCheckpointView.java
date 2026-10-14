package com.acme.finance.leasing.remeasurement.checkpoint;

/** How screens and exports show a capped remeasurement checkpoint. */
public record CappedRemeasurementCheckpointView(
        String code,
        String label,
        String minimum,
        String marginText,
        String statusLabel) {}
