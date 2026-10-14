package com.acme.finance.credit.exposure.claim;

/** How screens and exports show a exposure metric. */
public record ExposureMetricView(
        String code,
        String title,
        String phone,
        String costCenter,
        String exposure,
        String statusLabel) {}
