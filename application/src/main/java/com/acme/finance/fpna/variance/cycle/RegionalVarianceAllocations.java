package com.acme.finance.fpna.variance.cycle;

public final class RegionalVarianceAllocations {
    private RegionalVarianceAllocations() {}

    /** Starts a regional variance allocation in status proposed. */
    public static RegionalVarianceAllocation newRegionalVarianceAllocation(String code, String title) {
        return new RegionalVarianceAllocation(
                code,
                title,
                "",
                "",
                0.0,
                0,
                false,
                0.0,
                "",
                "",
                RegionalVarianceAllocationStatus.PROPOSED);
    }
}
