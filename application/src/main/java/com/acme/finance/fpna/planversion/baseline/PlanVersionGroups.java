package com.acme.finance.fpna.planversion.baseline;

public final class PlanVersionGroups {
    private PlanVersionGroups() {}

    /** Starts a plan version group in status open. */
    public static PlanVersionGroup newPlanVersionGroup(String code, String label) {
        return new PlanVersionGroup(code, label, 0.0, 0.0, "", 0.0, 0.0, PlanVersionGroupStatus.OPEN);
    }
}
