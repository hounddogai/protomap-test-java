package com.acme.finance.cashmgmt.sweep.sweepnotice;

/** How screens and exports show a primary sweep forecast. */
public record PrimarySweepForecastView(
        String code,
        String name,
        String sequence,
        String quantity,
        String title,
        String createdAt,
        String locale,
        String capacity,
        String limit,
        String unitText,
        String valueDateText,
        String statusLabel) {}
