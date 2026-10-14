package com.acme.finance.regreport.validation.budget;

/** How screens and exports show a legacy validation threshold. */
public record LegacyValidationThresholdView(
        String codeText,
        String label,
        String pinned,
        String glAccountText,
        String threshold,
        String minimum,
        String capacityText,
        String startsAt,
        String rateText,
        String retriesText,
        String statusLabel) {}
