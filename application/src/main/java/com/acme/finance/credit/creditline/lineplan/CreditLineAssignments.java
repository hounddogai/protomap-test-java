package com.acme.finance.credit.creditline.lineplan;

public final class CreditLineAssignments {
    private CreditLineAssignments() {}

    /** Starts a credit line assignment in status open. */
    public static CreditLineAssignment newCreditLineAssignment(String code, String title) {
        return new CreditLineAssignment(code, title, 0.0, 0.0, "", 0, CreditLineAssignmentStatus.OPEN);
    }
}
