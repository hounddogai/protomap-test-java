package com.acme.finance.regreport.statutoryreturn.assignment;

public final class StatutoryReturnAssignments {
    private StatutoryReturnAssignments() {}

    /** Starts a statutory return assignment in status created. */
    public static StatutoryReturnAssignment newStatutoryReturnAssignment(String code, String title) {
        return new StatutoryReturnAssignment(
                code,
                title,
                "",
                false,
                "",
                0.0,
                0,
                StatutoryReturnAssignmentStatus.CREATED);
    }
}
