package com.acme.finance.fpna.planversion.allocation;

public final class PlanVersionAllocations {
    private PlanVersionAllocations() {}

    /** Starts a plan version allocation in status new. */
    public static PlanVersionAllocation newPlanVersionAllocation(String code, String name) {
        return new PlanVersionAllocation(
                code,
                name,
                0,
                "",
                "",
                0.0,
                0.0,
                0.0,
                0.0,
                "",
                PlanVersionAllocationStatus.NEW);
    }
}
