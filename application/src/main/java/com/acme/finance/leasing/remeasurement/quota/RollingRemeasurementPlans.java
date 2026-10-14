package com.acme.finance.leasing.remeasurement.quota;

public final class RollingRemeasurementPlans {
    private RollingRemeasurementPlans() {}

    /** Starts a rolling remeasurement plan in status idle. */
    public static RollingRemeasurementPlan newRollingRemeasurementPlan(String code, String title) {
        return new RollingRemeasurementPlan(
                code,
                title,
                0,
                0.0,
                0.0,
                0.0,
                0.0,
                0,
                "",
                RollingRemeasurementPlanStatus.IDLE);
    }
}
