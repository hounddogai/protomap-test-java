package com.acme.finance.credit.covenant.rollup;

/** How screens and exports show a covenant rollup. */
public record CovenantRollupView(
        String codeText,
        String name,
        String phone,
        String ceiling,
        String interestRate,
        String currencyText,
        String statusLabel) {}
