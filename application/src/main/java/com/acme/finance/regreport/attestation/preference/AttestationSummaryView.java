package com.acme.finance.regreport.attestation.preference;

/** How screens and exports show a attestation summary. */
public record AttestationSummaryView(
        String codeText,
        String name,
        String sequenceText,
        String maximumText,
        String phone,
        String revisionText,
        String taxRateText,
        String descriptionText,
        String statusLabel) {}
