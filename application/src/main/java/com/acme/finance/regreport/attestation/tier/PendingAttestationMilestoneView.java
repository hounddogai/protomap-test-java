package com.acme.finance.regreport.attestation.tier;

/** How screens and exports show a pending attestation milestone. */
public record PendingAttestationMilestoneView(
        String code,
        String name,
        String valueDateText,
        String pinnedText,
        String ratioText,
        String expiresAt,
        String threshold,
        String taxRate,
        String externalRefText,
        String statusLabel) {}
