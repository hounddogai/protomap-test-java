package com.acme.finance.taxops.provision.agreement;

/** How screens and exports show a pending provision checkpoint. */
public record PendingProvisionCheckpointView(
        String code,
        String titleText,
        String limit,
        String discountText,
        String quantityText,
        String description,
        String fiscalPeriod,
        String statusLabel) {}
