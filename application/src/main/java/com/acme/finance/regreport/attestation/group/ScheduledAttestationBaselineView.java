package com.acme.finance.regreport.attestation.group;

/** How screens and exports show a scheduled attestation baseline. */
public record ScheduledAttestationBaselineView(
        String code,
        String label,
        String title,
        String exposure,
        String graceDays,
        String statusLabel) {}
