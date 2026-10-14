package com.acme.finance.credit.exposure.threshold;

/** How screens and exports show a exposure rollup. */
public record ExposureRollupView(
        String code,
        String labelText,
        String visibleText,
        String windowDaysText,
        String timezone,
        String attempts,
        String endsAtText,
        String threshold,
        String cost,
        String principalText,
        String statusLabel) {}
