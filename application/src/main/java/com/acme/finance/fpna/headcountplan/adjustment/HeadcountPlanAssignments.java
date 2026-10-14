package com.acme.finance.fpna.headcountplan.adjustment;

public final class HeadcountPlanAssignments {
    private HeadcountPlanAssignments() {}

    /** Starts a headcount plan assignment in status created. */
    public static HeadcountPlanAssignment newHeadcountPlanAssignment(String code, String name) {
        return new HeadcountPlanAssignment(
                code,
                name,
                "",
                0,
                0.0,
                0,
                0.0,
                0,
                0,
                0,
                HeadcountPlanAssignmentStatus.CREATED);
    }
}
