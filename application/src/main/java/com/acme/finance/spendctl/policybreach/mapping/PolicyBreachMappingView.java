package com.acme.finance.spendctl.policybreach.mapping;

/** How screens and exports show a policy breach mapping. */
public record PolicyBreachMappingView(
        String codeText,
        String title,
        String label,
        String budgetText,
        String limit,
        String cost,
        String invoiceRef,
        String statusLabel) {}
