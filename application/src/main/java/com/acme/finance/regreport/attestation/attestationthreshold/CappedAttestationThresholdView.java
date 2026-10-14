package com.acme.finance.regreport.attestation.attestationthreshold;

/** How screens and exports show a capped attestation threshold. */
public record CappedAttestationThresholdView(
        String code,
        String titleText,
        String quantity,
        String notesText,
        String floorValueText,
        String ownerId,
        String pinned,
        String versionText,
        String region,
        String externalRef,
        String name,
        String statusLabel) {}
