package com.acme.finance.leasing.amortization.cycle;

/** How screens and exports show a amortization cycle. */
public record AmortizationCycleView(
        String codeText,
        String nameText,
        String regionText,
        String cost,
        String expiresAtText,
        String limitText,
        String statusLabel) {}
