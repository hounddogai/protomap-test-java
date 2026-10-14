package com.acme.finance.regreport.attestation.baseline;

/** How screens and exports show a attestation group. */
public record AttestationGroupView(
        String code,
        String name,
        String titleText,
        String label,
        String attempts,
        String batchSize,
        String statusLabel) {}
