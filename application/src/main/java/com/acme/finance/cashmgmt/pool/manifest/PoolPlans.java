package com.acme.finance.cashmgmt.pool.manifest;

public final class PoolPlans {
    private PoolPlans() {}

    /** Starts a pool plan in status proposed. */
    public static PoolPlan newPoolPlan(String code, String label) {
        return new PoolPlan(code, label, 0.0, "", false, 0.0, 0, PoolPlanStatus.PROPOSED);
    }
}
