package com.acme.finance.regreport.attestation.claim;

/** How screens and exports show a strict attestation request. */
public record StrictAttestationRequestView(
        String code,
        String label,
        String floorValue,
        String country,
        String valueDateText,
        String ceilingText,
        String statusLabel) {}
