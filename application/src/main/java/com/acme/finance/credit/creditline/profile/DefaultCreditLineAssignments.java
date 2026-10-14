package com.acme.finance.credit.creditline.profile;

public final class DefaultCreditLineAssignments {
    private DefaultCreditLineAssignments() {}

    /** Starts a default credit line assignment in status idle. */
    public static DefaultCreditLineAssignment newDefaultCreditLineAssignment(String code, String label) {
        return new DefaultCreditLineAssignment(code, label, 0, "", "", 0, 0, DefaultCreditLineAssignmentStatus.IDLE);
    }
}
