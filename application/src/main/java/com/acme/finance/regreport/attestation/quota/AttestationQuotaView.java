package com.acme.finance.regreport.attestation.quota;

/** How screens and exports show a attestation quota. */
public record AttestationQuotaView(
        String code,
        String titleText,
        String endsAt,
        String ownerIdText,
        String contactEmail,
        String notesText,
        String summaryText,
        String maximum,
        String weightText,
        String countryText,
        String statusLabel) {}
