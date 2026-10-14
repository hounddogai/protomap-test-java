package com.acme.finance.regreport.attestation.attestationclaim;

/** How screens and exports show a default attestation claim. */
public record DefaultAttestationClaimView(
        String code,
        String title,
        String costCenter,
        String pinnedText,
        String minimum,
        String valueDate,
        String statusLabel) {}
