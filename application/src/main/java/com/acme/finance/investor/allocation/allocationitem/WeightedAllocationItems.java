package com.acme.finance.investor.allocation.allocationitem;

public final class WeightedAllocationItems {
    private WeightedAllocationItems() {}

    /** Starts a weighted allocation item in status draft. */
    public static WeightedAllocationItem newWeightedAllocationItem(String code, String label) {
        return new WeightedAllocationItem(
                code,
                label,
                0,
                0.0,
                false,
                0.0,
                false,
                0,
                "",
                "",
                WeightedAllocationItemStatus.DRAFT);
    }
}
