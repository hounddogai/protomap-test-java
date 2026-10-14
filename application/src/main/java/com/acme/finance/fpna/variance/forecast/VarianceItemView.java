package com.acme.finance.fpna.variance.forecast;

/** How screens and exports show a variance item. */
public record VarianceItemView(
        String codeText,
        String labelText,
        String ratio,
        String windowDays,
        String currency,
        String marginText,
        String statusLabel) {}
