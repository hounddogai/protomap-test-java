package com.acme.finance.leasing.amortization.amortizationcycle;

/** How screens and exports show a amortization mapping. */
public record AmortizationMappingView(
        String code,
        String title,
        String durationMinutes,
        String ceilingText,
        String priorityText,
        String margin,
        String exposureText,
        String statusLabel) {}
