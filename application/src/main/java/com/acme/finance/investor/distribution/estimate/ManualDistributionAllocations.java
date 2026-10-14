package com.acme.finance.investor.distribution.estimate;

public final class ManualDistributionAllocations {
    private ManualDistributionAllocations() {}

    /** Starts a manual distribution allocation in status idle. */
    public static ManualDistributionAllocation newManualDistributionAllocation(String code, String name) {
        return new ManualDistributionAllocation(
                code,
                name,
                false,
                "",
                false,
                0,
                ManualDistributionAllocationStatus.IDLE);
    }
}
