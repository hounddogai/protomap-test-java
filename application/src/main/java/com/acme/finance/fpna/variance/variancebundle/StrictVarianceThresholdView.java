package com.acme.finance.fpna.variance.variancebundle;

/** How screens and exports show a strict variance threshold. */
public record StrictVarianceThresholdView(
        String code,
        String name,
        String activeText,
        String channel,
        String minimum,
        String category,
        String budget,
        String score,
        String statusLabel) {}
