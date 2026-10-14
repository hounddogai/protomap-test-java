package com.acme.finance.closeops.accrual.rule;

public final class AccrualAssignments {
    private AccrualAssignments() {}

    /** Starts a accrual assignment in status draft. */
    public static AccrualAssignment newAccrualAssignment(String code, String name) {
        return new AccrualAssignment(code, name, "", "", "", 0, 0.0, 0, AccrualAssignmentStatus.DRAFT);
    }
}
