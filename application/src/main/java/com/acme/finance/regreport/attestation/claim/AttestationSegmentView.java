package com.acme.finance.regreport.attestation.claim;

/** How screens and exports show a attestation segment. */
public record AttestationSegmentView(
        String code,
        String nameText,
        String fxRateText,
        String minimumText,
        String entityCode,
        String archived,
        String createdAt,
        String channelText,
        String title,
        String counterparty,
        String statusLabel) {}
