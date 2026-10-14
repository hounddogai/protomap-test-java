package com.acme.finance.credit.covenant.allocation;

/** How screens and exports show a covenant policy. */
public record CovenantPolicyView(
        String codeText,
        String nameText,
        String exposure,
        String descriptionText,
        String graceDays,
        String visibleText,
        String maximum,
        String threshold,
        String interestRateText,
        String statusLabel) {}
