package com.acme.finance.fpna.planversion.versionallocation;

public final class RegionalPlanVersionAllocations {
    private RegionalPlanVersionAllocations() {}

    /** Starts a regional plan version allocation in status proposed. */
    public static RegionalPlanVersionAllocation newRegionalPlanVersionAllocation(String code, String label) {
        return new RegionalPlanVersionAllocation(
                code,
                label,
                0,
                "",
                0.0,
                0,
                0,
                "",
                0.0,
                RegionalPlanVersionAllocationStatus.PROPOSED);
    }
}
