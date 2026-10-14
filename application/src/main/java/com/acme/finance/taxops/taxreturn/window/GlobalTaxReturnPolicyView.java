package com.acme.finance.taxops.taxreturn.window;

/** How screens and exports show a global tax return policy. */
public record GlobalTaxReturnPolicyView(
        String codeText,
        String name,
        String exposure,
        String endsAtText,
        String taxRate,
        String approvedText,
        String statusLabel) {}
