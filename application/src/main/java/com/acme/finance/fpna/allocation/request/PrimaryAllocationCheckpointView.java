package com.acme.finance.fpna.allocation.request;

/** How screens and exports show a primary allocation checkpoint. */
public record PrimaryAllocationCheckpointView(
        String code,
        String nameText,
        String archivedText,
        String thresholdText,
        String amountText,
        String currency,
        String externalRef,
        String statusLabel) {}
