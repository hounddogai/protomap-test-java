package com.acme.finance.regreport.attestation.target;

/** How screens and exports show a global attestation target. */
public record GlobalAttestationTargetView(
        String code,
        String nameText,
        String bookingDate,
        String contactEmailText,
        String channelText,
        String cost,
        String graceDays,
        String costCenter,
        String exposure,
        String expiresAtText,
        String statusLabel) {}
