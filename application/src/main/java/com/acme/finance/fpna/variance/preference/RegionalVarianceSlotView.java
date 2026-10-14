package com.acme.finance.fpna.variance.preference;

/** How screens and exports show a regional variance slot. */
public record RegionalVarianceSlotView(
        String codeText,
        String name,
        String rate,
        String maximum,
        String startsAtText,
        String retriesText,
        String timezone,
        String unit,
        String region,
        String statusLabel) {}
