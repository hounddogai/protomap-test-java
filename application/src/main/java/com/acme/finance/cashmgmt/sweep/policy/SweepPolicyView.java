package com.acme.finance.cashmgmt.sweep.policy;

/** How screens and exports show a sweep policy. */
public record SweepPolicyView(
        String codeText,
        String label,
        String entityCode,
        String durationMinutes,
        String contactEmail,
        String expiresAtText,
        String valueDate,
        String ceiling,
        String statusLabel) {}
