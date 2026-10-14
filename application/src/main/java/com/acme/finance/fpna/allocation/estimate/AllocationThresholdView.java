package com.acme.finance.fpna.allocation.estimate;

/** How screens and exports show a allocation threshold. */
public record AllocationThresholdView(
        String code,
        String name,
        String ceiling,
        String locale,
        String currencyText,
        String statusLabel) {}
