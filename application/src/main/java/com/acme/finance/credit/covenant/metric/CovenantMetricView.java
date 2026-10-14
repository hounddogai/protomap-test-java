package com.acme.finance.credit.covenant.metric;

/** How screens and exports show a covenant metric. */
public record CovenantMetricView(
        String code,
        String name,
        String entityCode,
        String durationMinutes,
        String tenorDays,
        String threshold,
        String checksum,
        String statusLabel) {}
