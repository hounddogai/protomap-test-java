package com.acme.finance.regreport.attestation.claim;

/** How screens and exports show a legacy attestation claim. */
public record LegacyAttestationClaimView(
        String code,
        String label,
        String checksum,
        String nameText,
        String batchSize,
        String windowDays,
        String summary,
        String statusLabel) {}
