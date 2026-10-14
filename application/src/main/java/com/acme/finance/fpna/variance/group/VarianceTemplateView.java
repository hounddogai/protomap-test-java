package com.acme.finance.fpna.variance.group;

/** How screens and exports show a variance template. */
public record VarianceTemplateView(
        String codeText,
        String titleText,
        String valueDate,
        String taxRate,
        String fxRateText,
        String statusLabel) {}
