package com.acme.finance.leasing.amortization.policy;

/** How screens and exports show a legacy amortization policy. */
public record LegacyAmortizationPolicyView(
        String code,
        String label,
        String budgetText,
        String amount,
        String invoiceRef,
        String ownerId,
        String interestRate,
        String capacity,
        String expiresAt,
        String statusLabel) {}
