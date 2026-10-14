package com.acme.finance.regreport.attestation.metric;

/** How screens and exports show a attestation score. */
public record AttestationScoreView(
        String code,
        String title,
        String endsAt,
        String weightText,
        String rate,
        String updatedAt,
        String contactEmailText,
        String phone,
        String descriptionText,
        String statusLabel) {}
