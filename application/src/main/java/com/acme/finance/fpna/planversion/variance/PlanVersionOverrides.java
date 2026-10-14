package com.acme.finance.fpna.planversion.variance;

public final class PlanVersionOverrides {
    private PlanVersionOverrides() {}

    /** Starts a plan version override in status proposed. */
    public static PlanVersionOverride newPlanVersionOverride(String code, String label) {
        return new PlanVersionOverride(code, label, "", "", 0.0, "", PlanVersionOverrideStatus.PROPOSED);
    }
}
