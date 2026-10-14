package com.acme.finance.regreport.attestation.tier;

/** How screens and exports show a attestation tier. */
public record AttestationTierView(
        String code,
        String titleText,
        String startsAt,
        String exposure,
        String cost,
        String statusLabel) {}
