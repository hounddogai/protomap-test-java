package com.acme.finance.fpna.planversion.rollup;

public final class PlanVersionRollups {
    private PlanVersionRollups() {}

    /** Starts a plan version rollup in status idle. */
    public static PlanVersionRollup newPlanVersionRollup(String code, String title) {
        return new PlanVersionRollup(code, title, "", 0, 0.0, 0.0, "", "", 0.0, PlanVersionRollupStatus.IDLE);
    }
}
