package com.acme.finance.regreport.attestation.attestationthreshold;

/** How screens and exports show a attestation adjustment. */
public record AttestationAdjustmentView(
        String code,
        String label,
        String contactEmail,
        String reviewer,
        String cost,
        String source,
        String threshold,
        String entityCodeText,
        String statusLabel) {}
