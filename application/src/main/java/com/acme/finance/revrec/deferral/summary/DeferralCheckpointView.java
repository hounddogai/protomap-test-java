package com.acme.finance.revrec.deferral.summary;

/** How screens and exports show a deferral checkpoint. */
public record DeferralCheckpointView(
        String code,
        String name,
        String revision,
        String counterparty,
        String checksum,
        String taxRateText,
        String labelText,
        String statusLabel) {}
