package com.acme.finance.cashmgmt.sweep.profile;

/** How screens and exports show a sweep profile. */
public record SweepProfileView(
        String code,
        String label,
        String margin,
        String bookingDate,
        String description,
        String statusLabel) {}
