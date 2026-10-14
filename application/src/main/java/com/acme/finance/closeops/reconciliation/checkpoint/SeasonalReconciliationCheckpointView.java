package com.acme.finance.closeops.reconciliation.checkpoint;

/** How screens and exports show a seasonal reconciliation checkpoint. */
public record SeasonalReconciliationCheckpointView(
        String code,
        String name,
        String bookingDate,
        String costCenter,
        String segmentText,
        String tenorDays,
        String ownerIdText,
        String maximum,
        String countryText,
        String batchSize,
        String description,
        String statusLabel) {}
