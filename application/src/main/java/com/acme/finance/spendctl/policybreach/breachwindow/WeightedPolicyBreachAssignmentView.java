package com.acme.finance.spendctl.policybreach.breachwindow;

/** How screens and exports show a weighted policy breach assignment. */
public record WeightedPolicyBreachAssignmentView(
        String code,
        String label,
        String bookingDate,
        String country,
        String fxRate,
        String statusLabel) {}
