package com.acme.finance.regreport.attestation.ledger;

/** How screens and exports show a legacy attestation preference. */
public record LegacyAttestationPreferenceView(
        String codeText,
        String label,
        String ownerId,
        String costCenter,
        String tenorDays,
        String reviewer,
        String counterparty,
        String statusLabel) {}
