package com.acme.finance.regreport.attestation.baseline;

/** How screens and exports show a adaptive attestation entry. */
public record AdaptiveAttestationEntryView(
        String codeText,
        String label,
        String limit,
        String titleText,
        String amount,
        String statusLabel) {}
