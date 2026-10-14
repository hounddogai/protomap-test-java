package com.acme.finance.investor.allocation.allocationvariance;

/** How screens and exports show a primary allocation variance. */
public record PrimaryAllocationVarianceView(
        String codeText,
        String name,
        String rate,
        String budgetText,
        String label,
        String statusLabel) {}
