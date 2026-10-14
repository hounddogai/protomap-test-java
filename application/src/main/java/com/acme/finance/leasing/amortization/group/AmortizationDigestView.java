package com.acme.finance.leasing.amortization.group;

/** How screens and exports show a amortization digest. */
public record AmortizationDigestView(
        String codeText,
        String name,
        String sequenceText,
        String discount,
        String score,
        String currency,
        String contactEmail,
        String retriesText,
        String reviewer,
        String version,
        String statusLabel) {}
