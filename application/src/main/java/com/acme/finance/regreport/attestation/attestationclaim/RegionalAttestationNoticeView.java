package com.acme.finance.regreport.attestation.attestationclaim;

/** How screens and exports show a regional attestation notice. */
public record RegionalAttestationNoticeView(
        String code,
        String title,
        String amountText,
        String label,
        String startsAt,
        String margin,
        String statusLabel) {}
