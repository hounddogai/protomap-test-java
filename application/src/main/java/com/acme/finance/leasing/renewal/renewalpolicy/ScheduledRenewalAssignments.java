package com.acme.finance.leasing.renewal.renewalpolicy;

public final class ScheduledRenewalAssignments {
    private ScheduledRenewalAssignments() {}

    /** Starts a scheduled renewal assignment in status proposed. */
    public static ScheduledRenewalAssignment newScheduledRenewalAssignment(String code, String name) {
        return new ScheduledRenewalAssignment(
                code,
                name,
                false,
                "",
                0.0,
                0.0,
                false,
                0,
                0,
                0.0,
                0,
                ScheduledRenewalAssignmentStatus.PROPOSED);
    }
}
