package com.acme.finance.closeops.periodclose.allocation;

public final class WeightedPeriodCloseAllocations {
    private WeightedPeriodCloseAllocations() {}

    /** Starts a weighted period close allocation in status new. */
    public static WeightedPeriodCloseAllocation newWeightedPeriodCloseAllocation(String code, String label) {
        return new WeightedPeriodCloseAllocation(
                code,
                label,
                "",
                0,
                "",
                0.0,
                0.0,
                WeightedPeriodCloseAllocationStatus.NEW);
    }
}
