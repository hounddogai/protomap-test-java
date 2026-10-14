package com.acme.finance.regreport.attestation.attestationclaim;

/** How screens and exports show a seasonal attestation reservation. */
public record SeasonalAttestationReservationView(
        String code,
        String nameText,
        String createdAt,
        String floorValue,
        String glAccountText,
        String minimumText,
        String durationMinutes,
        String discountText,
        String expiresAt,
        String ratio,
        String statusLabel) {}
