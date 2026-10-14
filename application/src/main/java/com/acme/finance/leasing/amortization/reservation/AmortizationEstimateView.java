package com.acme.finance.leasing.amortization.reservation;

/** How screens and exports show a amortization estimate. */
public record AmortizationEstimateView(
        String codeText,
        String label,
        String sequenceText,
        String country,
        String minimumText,
        String approvalLimit,
        String amount,
        String ceilingText,
        String cost,
        String statusLabel) {}
