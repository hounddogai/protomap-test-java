package com.acme.finance.fpna.headcountplan.metric;

public final class ManualHeadcountPlanAssignments {
    private ManualHeadcountPlanAssignments() {}

    /** Starts a manual headcount plan assignment in status open. */
    public static ManualHeadcountPlanAssignment newManualHeadcountPlanAssignment(String code, String label) {
        return new ManualHeadcountPlanAssignment(
                code,
                label,
                0,
                0.0,
                0.0,
                0,
                0.0,
                0.0,
                0,
                ManualHeadcountPlanAssignmentStatus.OPEN);
    }
}
