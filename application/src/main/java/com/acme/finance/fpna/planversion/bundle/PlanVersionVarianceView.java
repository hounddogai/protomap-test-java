package com.acme.finance.fpna.planversion.bundle;

/** How screens and exports show a plan version variance. */
public record PlanVersionVarianceView(
        String codeText,
        String title,
        String counterparty,
        String category,
        String approved,
        String unitText,
        String invoiceRefText,
        String amountText,
        String interestRate,
        String statusLabel) {}
