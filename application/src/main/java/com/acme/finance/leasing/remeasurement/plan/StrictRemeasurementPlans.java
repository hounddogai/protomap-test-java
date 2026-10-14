package com.acme.finance.leasing.remeasurement.plan;

public final class StrictRemeasurementPlans {
    private StrictRemeasurementPlans() {}

    /** Starts a strict remeasurement plan in status requested. */
    public static StrictRemeasurementPlan newStrictRemeasurementPlan(String code, String name) {
        return new StrictRemeasurementPlan(code, name, 0, false, "", "", StrictRemeasurementPlanStatus.REQUESTED);
    }
}
