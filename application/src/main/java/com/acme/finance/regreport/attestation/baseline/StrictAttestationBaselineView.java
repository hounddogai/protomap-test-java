package com.acme.finance.regreport.attestation.baseline;

/** How screens and exports show a strict attestation baseline. */
public record StrictAttestationBaselineView(
        String codeText,
        String labelText,
        String weight,
        String ceiling,
        String unit,
        String name,
        String retries,
        String minimum,
        String batchSizeText,
        String statusLabel) {}
