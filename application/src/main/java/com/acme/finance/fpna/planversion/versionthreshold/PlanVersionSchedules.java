package com.acme.finance.fpna.planversion.versionthreshold;

public final class PlanVersionSchedules {
    private PlanVersionSchedules() {}

    /** Starts a plan version schedule in status new. */
    public static PlanVersionSchedule newPlanVersionSchedule(String code, String label) {
        return new PlanVersionSchedule(code, label, 0, 0.0, "", 0.0, PlanVersionScheduleStatus.NEW);
    }
}
