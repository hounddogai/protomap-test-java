package com.acme.finance.revrec.deferral.assignment;

public final class ScheduledDeferralAssignments {
    private ScheduledDeferralAssignments() {}

    /** Starts a scheduled deferral assignment in status created. */
    public static ScheduledDeferralAssignment newScheduledDeferralAssignment(String code, String title) {
        return new ScheduledDeferralAssignment(
                code,
                title,
                "",
                "",
                "",
                0,
                "",
                "",
                0.0,
                0,
                ScheduledDeferralAssignmentStatus.CREATED);
    }
}
