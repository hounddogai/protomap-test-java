package com.acme.finance.leasing.remeasurement.window;

/** How screens and exports show a capped remeasurement schedule. */
public record CappedRemeasurementScheduleView(
        String code,
        String title,
        String version,
        String durationMinutes,
        String priority,
        String statusLabel) {}
