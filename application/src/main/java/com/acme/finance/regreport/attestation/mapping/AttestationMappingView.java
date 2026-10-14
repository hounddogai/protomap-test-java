package com.acme.finance.regreport.attestation.mapping;

/** How screens and exports show a attestation mapping. */
public record AttestationMappingView(
        String codeText,
        String label,
        String budget,
        String costCenter,
        String sourceText,
        String statusLabel) {}
