package com.acme.finance.fpna.allocation.overrideitem;

public final class WeightedAllocationEntries {
    private WeightedAllocationEntries() {}

    /** Starts a weighted allocation entry in status open. */
    public static WeightedAllocationEntry newWeightedAllocationEntry(String code, String title) {
        return new WeightedAllocationEntry(code, title, 0.0, false, 0, WeightedAllocationEntryStatus.OPEN);
    }
}
