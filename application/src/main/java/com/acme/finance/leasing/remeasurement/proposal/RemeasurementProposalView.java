package com.acme.finance.leasing.remeasurement.proposal;

/** How screens and exports show a remeasurement proposal. */
public record RemeasurementProposalView(
        String code,
        String name,
        String segmentText,
        String country,
        String durationMinutesText,
        String capacity,
        String updatedAt,
        String description,
        String statusLabel) {}
