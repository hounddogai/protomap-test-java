package com.acme.finance.credit.exposure.allocation;

public final class AdaptiveExposureAllocations {
    private AdaptiveExposureAllocations() {}

    /** Starts a adaptive exposure allocation in status proposed. */
    public static AdaptiveExposureAllocation newAdaptiveExposureAllocation(String code, String name) {
        return new AdaptiveExposureAllocation(
                code,
                name,
                "",
                0.0,
                "",
                0.0,
                "",
                "",
                0,
                AdaptiveExposureAllocationStatus.PROPOSED);
    }
}
