package com.acme.finance.fpna.variance.template;

/** How screens and exports show a capped variance template. */
public record CappedVarianceTemplateView(
        String code,
        String label,
        String expiresAt,
        String weightText,
        String taxRate,
        String segment,
        String statusLabel) {}
