package com.acme.finance.fpna.allocation.plan;

public final class AllocationPlans {
    private AllocationPlans() {}

    /** Starts a allocation plan in status new. */
    public static AllocationPlan newAllocationPlan(String code, String label) {
        return new AllocationPlan(code, label, 0.0, "", 0, 0.0, 0, AllocationPlanStatus.NEW);
    }
}
