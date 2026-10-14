package com.acme.finance.leasing.amortization.amortizationoverride;

/** How screens and exports show a amortization template. */
public record AmortizationTemplateView(
        String code,
        String label,
        String externalRefText,
        String taxRate,
        String unitText,
        String statusLabel) {}
