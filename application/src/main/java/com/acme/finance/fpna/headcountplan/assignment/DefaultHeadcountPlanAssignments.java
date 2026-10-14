package com.acme.finance.fpna.headcountplan.assignment;

public final class DefaultHeadcountPlanAssignments {
    private DefaultHeadcountPlanAssignments() {}

    /** Starts a default headcount plan assignment in status created. */
    public static DefaultHeadcountPlanAssignment newDefaultHeadcountPlanAssignment(String code, String title) {
        return new DefaultHeadcountPlanAssignment(
                code,
                title,
                "",
                "",
                "",
                0.0,
                0.0,
                0,
                0.0,
                "",
                0.0,
                DefaultHeadcountPlanAssignmentStatus.CREATED);
    }
}
