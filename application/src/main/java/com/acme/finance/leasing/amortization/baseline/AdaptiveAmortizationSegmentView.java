package com.acme.finance.leasing.amortization.baseline;

/** How screens and exports show a adaptive amortization segment. */
public record AdaptiveAmortizationSegmentView(
        String codeText,
        String titleText,
        String maximumText,
        String attempts,
        String windowDaysText,
        String phone,
        String statusLabel) {}
