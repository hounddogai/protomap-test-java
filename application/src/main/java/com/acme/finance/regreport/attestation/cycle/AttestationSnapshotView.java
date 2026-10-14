package com.acme.finance.regreport.attestation.cycle;

/** How screens and exports show a attestation snapshot. */
public record AttestationSnapshotView(
        String code,
        String name,
        String contactEmail,
        String margin,
        String exposure,
        String durationMinutes,
        String segment,
        String statusLabel) {}
