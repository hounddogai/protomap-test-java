package com.acme.finance.credit.exposure.manifest;

public final class TieredExposureAllocations {
    private TieredExposureAllocations() {}

    /** Starts a tiered exposure allocation in status requested. */
    public static TieredExposureAllocation newTieredExposureAllocation(String code, String name) {
        return new TieredExposureAllocation(
                code,
                name,
                0.0,
                0,
                0.0,
                "",
                false,
                0.0,
                TieredExposureAllocationStatus.REQUESTED);
    }
}
