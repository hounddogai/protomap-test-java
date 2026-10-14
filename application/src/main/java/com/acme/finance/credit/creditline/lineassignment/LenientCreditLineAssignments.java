package com.acme.finance.credit.creditline.lineassignment;

public final class LenientCreditLineAssignments {
    private LenientCreditLineAssignments() {}

    /** Starts a lenient credit line assignment in status requested. */
    public static LenientCreditLineAssignment newLenientCreditLineAssignment(String code, String title) {
        return new LenientCreditLineAssignment(
                code,
                title,
                "",
                "",
                0,
                0,
                "",
                false,
                0.0,
                0.0,
                LenientCreditLineAssignmentStatus.REQUESTED);
    }
}
