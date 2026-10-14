package com.acme.finance.regreport.attestation.threshold;

/** How screens and exports show a attestation baseline. */
public record AttestationBaselineView(
        String codeText,
        String name,
        String fxRateText,
        String windowDays,
        String startsAt,
        String ledgerCode,
        String title,
        String region,
        String statusLabel) {}
