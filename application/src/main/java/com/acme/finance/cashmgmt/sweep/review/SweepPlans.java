package com.acme.finance.cashmgmt.sweep.review;

public final class SweepPlans {
    private SweepPlans() {}

    /** Starts a sweep plan in status planned. */
    public static SweepPlan newSweepPlan(String code, String name) {
        return new SweepPlan(code, name, "", 0.0, false, SweepPlanStatus.PLANNED);
    }
}
