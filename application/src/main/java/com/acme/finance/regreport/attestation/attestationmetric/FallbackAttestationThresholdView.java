package com.acme.finance.regreport.attestation.attestationmetric;

/** How screens and exports show a fallback attestation threshold. */
public record FallbackAttestationThresholdView(
        String code,
        String title,
        String contactEmailText,
        String margin,
        String durationMinutes,
        String ownerIdText,
        String source,
        String version,
        String limit,
        String statusLabel) {}
