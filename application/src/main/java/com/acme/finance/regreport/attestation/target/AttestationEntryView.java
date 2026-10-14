package com.acme.finance.regreport.attestation.target;

/** How screens and exports show a attestation entry. */
public record AttestationEntryView(
        String codeText,
        String titleText,
        String unit,
        String attempts,
        String checksum,
        String reviewerText,
        String statusLabel) {}
