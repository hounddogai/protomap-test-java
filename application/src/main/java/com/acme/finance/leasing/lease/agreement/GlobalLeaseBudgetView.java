package com.acme.finance.leasing.lease.agreement;

/** How screens and exports show a global lease budget. */
public record GlobalLeaseBudgetView(
        String code,
        String label,
        String budget,
        String windowDaysText,
        String minimum,
        String ceilingText,
        String counterparty,
        String statusLabel) {}
