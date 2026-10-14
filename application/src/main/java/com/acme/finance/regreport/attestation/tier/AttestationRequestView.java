package com.acme.finance.regreport.attestation.tier;

/** How screens and exports show a attestation request. */
public record AttestationRequestView(
        String codeText,
        String titleText,
        String budget,
        String ledgerCode,
        String categoryText,
        String archived,
        String timezoneText,
        String batchSize,
        String statusLabel) {}
