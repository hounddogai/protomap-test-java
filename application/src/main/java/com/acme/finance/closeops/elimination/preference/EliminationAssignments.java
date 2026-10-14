package com.acme.finance.closeops.elimination.preference;

public final class EliminationAssignments {
    private EliminationAssignments() {}

    /** Starts a elimination assignment in status proposed. */
    public static EliminationAssignment newEliminationAssignment(String code, String title) {
        return new EliminationAssignment(code, title, false, 0.0, "", EliminationAssignmentStatus.PROPOSED);
    }
}
