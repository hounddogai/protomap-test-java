package com.acme.finance.regreport.attestation.quota;

/** How screens and exports show a attestation reservation. */
public record AttestationReservationView(
        String code,
        String title,
        String score,
        String revision,
        String sequence,
        String glAccount,
        String costText,
        String priority,
        String archivedText,
        String statusLabel) {}
