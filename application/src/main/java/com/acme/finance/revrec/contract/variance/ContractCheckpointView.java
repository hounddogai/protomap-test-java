package com.acme.finance.revrec.contract.variance;

/** How screens and exports show a contract checkpoint. */
public record ContractCheckpointView(
        String code,
        String labelText,
        String expiresAt,
        String regionText,
        String updatedAt,
        String floorValueText,
        String ledgerCode,
        String statusLabel) {}
