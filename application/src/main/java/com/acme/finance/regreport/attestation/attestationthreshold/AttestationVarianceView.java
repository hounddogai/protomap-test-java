package com.acme.finance.regreport.attestation.attestationthreshold;

/** How screens and exports show a attestation variance. */
public record AttestationVarianceView(
        String codeText,
        String name,
        String phone,
        String visible,
        String ledgerCode,
        String attempts,
        String statusLabel) {}
