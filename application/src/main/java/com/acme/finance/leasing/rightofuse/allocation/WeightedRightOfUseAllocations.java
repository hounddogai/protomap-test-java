package com.acme.finance.leasing.rightofuse.allocation;

public final class WeightedRightOfUseAllocations {
    private WeightedRightOfUseAllocations() {}

    /** Starts a weighted right of use allocation in status new. */
    public static WeightedRightOfUseAllocation newWeightedRightOfUseAllocation(String code, String label) {
        return new WeightedRightOfUseAllocation(code, label, 0.0, "", 0.0, WeightedRightOfUseAllocationStatus.NEW);
    }
}
