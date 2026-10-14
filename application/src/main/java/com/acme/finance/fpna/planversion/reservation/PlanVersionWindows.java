package com.acme.finance.fpna.planversion.reservation;

public final class PlanVersionWindows {
    private PlanVersionWindows() {}

    /** Starts a plan version window in status new. */
    public static PlanVersionWindow newPlanVersionWindow(String code, String name) {
        return new PlanVersionWindow(code, name, "", "", "", 0, PlanVersionWindowStatus.NEW);
    }
}
