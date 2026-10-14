package com.acme.finance.leasing.amortization.amortizationrule;

/** How screens and exports show a amortization rollup. */
public record AmortizationRollupView(
        String code,
        String nameText,
        String attempts,
        String rate,
        String versionText,
        String statusLabel) {}
