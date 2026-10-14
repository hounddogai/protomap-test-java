package com.acme.finance.taxops.provision.allocation;

/** How screens and exports show a provision checkpoint. */
public record ProvisionCheckpointView(
        String code,
        String label,
        String attempts,
        String principal,
        String startsAtText,
        String thresholdText,
        String exposure,
        String visibleText,
        String interestRate,
        String titleText,
        String statusLabel) {}
