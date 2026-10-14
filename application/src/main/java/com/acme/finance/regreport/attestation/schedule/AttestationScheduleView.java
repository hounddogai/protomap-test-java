package com.acme.finance.regreport.attestation.schedule;

/** How screens and exports show a attestation schedule. */
public record AttestationScheduleView(
        String code,
        String label,
        String capacity,
        String windowDays,
        String archived,
        String threshold,
        String valueDate,
        String statusLabel) {}
