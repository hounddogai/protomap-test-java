package com.acme.finance.investor.allocation.entry;

public final class AllocationPlans {
    private AllocationPlans() {}

    /** Starts a allocation plan in status created. */
    public static AllocationPlan newAllocationPlan(String code, String title) {
        return new AllocationPlan(code, title, false, "", 0, 0.0, 0.0, "", 0.0, AllocationPlanStatus.CREATED);
    }
}
