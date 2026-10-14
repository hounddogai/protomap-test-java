package com.acme.finance.regreport.attestation.allocation;

/** How screens and exports show a attestation manifest. */
public record AttestationManifestView(
        String code,
        String label,
        String timezone,
        String unit,
        String contactEmail,
        String taxRate,
        String floorValue,
        String statusLabel) {}
