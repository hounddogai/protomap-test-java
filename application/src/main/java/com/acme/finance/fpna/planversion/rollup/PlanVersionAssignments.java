package com.acme.finance.fpna.planversion.rollup;

public final class PlanVersionAssignments {
    private PlanVersionAssignments() {}

    /** Starts a plan version assignment in status idle. */
    public static PlanVersionAssignment newPlanVersionAssignment(String code, String label) {
        return new PlanVersionAssignment(code, label, 0, 0, 0, PlanVersionAssignmentStatus.IDLE);
    }
}
