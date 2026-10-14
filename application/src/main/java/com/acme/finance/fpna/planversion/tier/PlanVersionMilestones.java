package com.acme.finance.fpna.planversion.tier;

public final class PlanVersionMilestones {
    private PlanVersionMilestones() {}

    /** Starts a plan version milestone in status new. */
    public static PlanVersionMilestone newPlanVersionMilestone(String code, String title) {
        return new PlanVersionMilestone(code, title, 0.0, 0, "", 0.0, 0.0, 0, "", PlanVersionMilestoneStatus.NEW);
    }
}
