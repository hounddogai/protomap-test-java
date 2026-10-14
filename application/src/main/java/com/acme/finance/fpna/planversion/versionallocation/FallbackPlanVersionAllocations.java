package com.acme.finance.fpna.planversion.versionallocation;

public final class FallbackPlanVersionAllocations {
    private FallbackPlanVersionAllocations() {}

    /** Starts a fallback plan version allocation in status proposed. */
    public static FallbackPlanVersionAllocation newFallbackPlanVersionAllocation(String code, String label) {
        return new FallbackPlanVersionAllocation(code, label, "", 0.0, 0, FallbackPlanVersionAllocationStatus.PROPOSED);
    }
}
