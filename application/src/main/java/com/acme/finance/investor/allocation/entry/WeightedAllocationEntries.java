package com.acme.finance.investor.allocation.entry;

public final class WeightedAllocationEntries {
    private WeightedAllocationEntries() {}

    /** Starts a weighted allocation entry in status new. */
    public static WeightedAllocationEntry newWeightedAllocationEntry(String code, String label) {
        return new WeightedAllocationEntry(
                code,
                label,
                "",
                "",
                0,
                false,
                0.0,
                0,
                0,
                "",
                0,
                WeightedAllocationEntryStatus.NEW);
    }
}
