package com.acme.finance.regreport.validation.budget;

/** How screens and exports show a weighted validation checkpoint. */
public record WeightedValidationCheckpointView(
        String code,
        String titleText,
        String fxRate,
        String amountText,
        String limitText,
        String statusLabel) {}
