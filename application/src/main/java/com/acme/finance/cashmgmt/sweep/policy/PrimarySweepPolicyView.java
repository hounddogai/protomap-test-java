package com.acme.finance.cashmgmt.sweep.policy;

/** How screens and exports show a primary sweep policy. */
public record PrimarySweepPolicyView(
        String code,
        String label,
        String timezone,
        String exposure,
        String approved,
        String cost,
        String attemptsText,
        String fxRate,
        String phoneText,
        String summary,
        String statusLabel) {}
