package com.acme.finance.taxops.taxlot.allocation;

/** How screens and exports show a batched tax lot allocation. */
public record BatchedTaxLotAllocationView(
        String code,
        String name,
        String retries,
        String interestRate,
        String createdAt,
        String ceiling,
        String approvalLimit,
        String glAccount,
        String maximum,
        String statusLabel) {}
