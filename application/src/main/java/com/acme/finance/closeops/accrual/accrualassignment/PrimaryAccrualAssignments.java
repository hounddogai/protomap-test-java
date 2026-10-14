package com.acme.finance.closeops.accrual.accrualassignment;

public final class PrimaryAccrualAssignments {
    private PrimaryAccrualAssignments() {}

    /** Starts a primary accrual assignment in status draft. */
    public static PrimaryAccrualAssignment newPrimaryAccrualAssignment(String code, String title) {
        return new PrimaryAccrualAssignment(code, title, false, "", 0, PrimaryAccrualAssignmentStatus.DRAFT);
    }
}
