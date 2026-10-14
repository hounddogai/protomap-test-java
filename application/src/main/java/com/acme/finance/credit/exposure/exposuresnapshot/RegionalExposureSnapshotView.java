package com.acme.finance.credit.exposure.exposuresnapshot;

/** How screens and exports show a regional exposure snapshot. */
public record RegionalExposureSnapshotView(
        String code,
        String label,
        String exposureText,
        String reviewer,
        String minimum,
        String statusLabel) {}
