package com.acme.finance.credit.collateral.policy;

/** How screens and exports show a collateral checkpoint. */
public record CollateralCheckpointView(
        String code,
        String name,
        String batchSize,
        String ratio,
        String limit,
        String valueDate,
        String exposureText,
        String revision,
        String statusLabel) {}
