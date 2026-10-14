package com.acme.finance.credit.exposure.segment;

/** How screens and exports show a regional exposure manifest. */
public record RegionalExposureManifestView(
        String code,
        String label,
        String windowDays,
        String pinned,
        String budget,
        String discountText,
        String tenorDays,
        String statusLabel) {}
