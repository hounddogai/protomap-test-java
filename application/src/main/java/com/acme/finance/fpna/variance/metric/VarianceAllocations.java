package com.acme.finance.fpna.variance.metric;

public final class VarianceAllocations {
    private VarianceAllocations() {}

    /** Starts a variance allocation in status new. */
    public static VarianceAllocation newVarianceAllocation(String code, String name) {
        return new VarianceAllocation(code, name, "", 0.0, "", "", 0.0, 0.0, VarianceAllocationStatus.NEW);
    }
}
