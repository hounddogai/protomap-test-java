package com.acme.finance.credit.exposure.manifest;

public final class ExposureAllocations {
    private ExposureAllocations() {}

    /** Starts a exposure allocation in status draft. */
    public static ExposureAllocation newExposureAllocation(String code, String title) {
        return new ExposureAllocation(code, title, "", 0.0, "", ExposureAllocationStatus.DRAFT);
    }
}
