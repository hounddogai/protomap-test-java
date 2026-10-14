package com.acme.finance.investor.commitment.allocation;

/** How screens and exports show a commitment allocation. */
public record CommitmentAllocationView(
        String codeText,
        String label,
        String taxRate,
        String counterparty,
        String floorValueText,
        String visible,
        String statusLabel) {}
