package com.acme.finance.regreport.attestation.schedule;

/** How screens and exports show a attestation claim. */
public record AttestationClaimView(
        String code,
        String titleText,
        String retries,
        String name,
        String capacityText,
        String expiresAt,
        String statusLabel) {}
