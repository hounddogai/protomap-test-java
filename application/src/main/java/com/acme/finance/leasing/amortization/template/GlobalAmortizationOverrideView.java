package com.acme.finance.leasing.amortization.template;

/** How screens and exports show a global amortization override. */
public record GlobalAmortizationOverrideView(
        String codeText,
        String title,
        String taxRate,
        String weightText,
        String graceDays,
        String statusLabel) {}
