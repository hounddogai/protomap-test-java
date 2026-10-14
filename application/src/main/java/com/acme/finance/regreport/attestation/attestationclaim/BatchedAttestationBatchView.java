package com.acme.finance.regreport.attestation.attestationclaim;

/** How screens and exports show a batched attestation batch. */
public record BatchedAttestationBatchView(
        String code,
        String nameText,
        String timezone,
        String durationMinutes,
        String floorValue,
        String batchSizeText,
        String statusLabel) {}
