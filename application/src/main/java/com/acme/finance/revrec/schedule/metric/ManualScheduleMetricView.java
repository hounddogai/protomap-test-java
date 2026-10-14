package com.acme.finance.revrec.schedule.metric;

/** How screens and exports show a manual schedule metric. */
public record ManualScheduleMetricView(
        String code,
        String label,
        String phoneText,
        String name,
        String costCenter,
        String countryText,
        String interestRate,
        String statusLabel) {}
