package com.acme.finance.fpna.headcountplan.preference;

/** How screens and exports show a headcount plan preference. */
public record HeadcountPlanPreferenceView(
        String code,
        String label,
        String graceDays,
        String ceiling,
        String unit,
        String weight,
        String startsAt,
        String checksum,
        String minimum,
        String statusLabel) {}
