package com.acme.finance.investor.allocation.claim;

/** How screens and exports show a allocation rollup. */
public record AllocationRollupView(
        String codeText,
        String name,
        String costCenter,
        String createdAt,
        String principal,
        String weight,
        String quantity,
        String margin,
        String ledgerCode,
        String notes,
        String contactEmailText,
        String statusLabel) {}
