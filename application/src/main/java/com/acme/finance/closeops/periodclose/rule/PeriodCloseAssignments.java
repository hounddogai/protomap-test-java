package com.acme.finance.closeops.periodclose.rule;

public final class PeriodCloseAssignments {
    private PeriodCloseAssignments() {}

    /** Starts a period close assignment in status proposed. */
    public static PeriodCloseAssignment newPeriodCloseAssignment(String code, String label) {
        return new PeriodCloseAssignment(code, label, "", 0.0, "", 0.0, "", 0, PeriodCloseAssignmentStatus.PROPOSED);
    }
}
