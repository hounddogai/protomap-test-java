package com.acme.finance.regreport.attestation.mapping;

/** How screens and exports show a pending attestation checkpoint. */
public record PendingAttestationCheckpointView(
        String code,
        String label,
        String unitText,
        String segment,
        String minimumText,
        String createdAt,
        String statusLabel) {}
