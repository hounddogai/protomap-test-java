package com.acme.finance.leasing.amortization.summary;

/** How screens and exports show a amortization policy. */
public record AmortizationPolicyView(
        String codeText,
        String name,
        String approved,
        String graceDaysText,
        String pinned,
        String statusLabel) {}
