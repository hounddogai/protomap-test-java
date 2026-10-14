package com.acme.finance.regreport.attestation.cycle;

/** How screens and exports show a attestation proposal. */
public record AttestationProposalView(
        String code,
        String labelText,
        String category,
        String regionText,
        String descriptionText,
        String reviewerText,
        String graceDays,
        String threshold,
        String expiresAtText,
        String statusLabel) {}
