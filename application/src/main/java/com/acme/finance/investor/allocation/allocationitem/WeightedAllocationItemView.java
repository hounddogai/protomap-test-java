package com.acme.finance.investor.allocation.allocationitem;

/** How screens and exports show a weighted allocation item. */
public record WeightedAllocationItemView(
        String code,
        String label,
        String batchSizeText,
        String approvalLimitText,
        String visible,
        String floorValue,
        String archived,
        String quantity,
        String fiscalPeriod,
        String checksum,
        String statusLabel) {}
