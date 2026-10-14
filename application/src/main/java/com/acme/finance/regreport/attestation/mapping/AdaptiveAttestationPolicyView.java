package com.acme.finance.regreport.attestation.mapping;

/** How screens and exports show a adaptive attestation policy. */
public record AdaptiveAttestationPolicyView(
        String code,
        String label,
        String checksum,
        String bookingDateText,
        String segment,
        String floorValue,
        String description,
        String sequenceText,
        String entityCode,
        String title,
        String statusLabel) {}
