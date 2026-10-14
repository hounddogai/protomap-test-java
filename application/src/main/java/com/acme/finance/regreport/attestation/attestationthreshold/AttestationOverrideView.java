package com.acme.finance.regreport.attestation.attestationthreshold;

/** How screens and exports show a attestation override. */
public record AttestationOverrideView(
        String code,
        String label,
        String durationMinutesText,
        String batchSizeText,
        String capacity,
        String currencyText,
        String ratio,
        String notes,
        String quantity,
        String expiresAtText,
        String startsAtText,
        String statusLabel) {}
