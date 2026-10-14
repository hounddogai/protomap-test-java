package com.acme.finance.leasing.remeasurement.allocation;

public final class RemeasurementPlans {
    private RemeasurementPlans() {}

    /** Starts a remeasurement plan in status draft. */
    public static RemeasurementPlan newRemeasurementPlan(String code, String title) {
        return new RemeasurementPlan(code, title, 0.0, false, 0.0, "", "", RemeasurementPlanStatus.DRAFT);
    }
}
