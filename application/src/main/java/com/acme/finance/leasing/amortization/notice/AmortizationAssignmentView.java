package com.acme.finance.leasing.amortization.notice;

/** How screens and exports show a amortization assignment. */
public record AmortizationAssignmentView(
        String code,
        String labelText,
        String reviewer,
        String approvalLimit,
        String timezone,
        String ceilingText,
        String statusLabel) {}
