package com.acme.finance.taxops.taxreturn.returnpolicy;

/** How screens and exports show a tiered tax return policy. */
public record TieredTaxReturnPolicyView(
        String code,
        String label,
        String taxRate,
        String limitText,
        String endsAt,
        String archived,
        String statusLabel) {}
