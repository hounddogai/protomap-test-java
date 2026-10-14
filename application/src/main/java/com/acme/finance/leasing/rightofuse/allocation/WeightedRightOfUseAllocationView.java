package com.acme.finance.leasing.rightofuse.allocation;

/** How screens and exports show a weighted right of use allocation. */
public record WeightedRightOfUseAllocationView(
        String code,
        String label,
        String ceiling,
        String sourceText,
        String weight,
        String statusLabel) {}
