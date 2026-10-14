package com.acme.finance.credit.covenant.template;

public final class CovenantAssignments {
    private CovenantAssignments() {}

    /** Starts a covenant assignment in status open. */
    public static CovenantAssignment newCovenantAssignment(String code, String label) {
        return new CovenantAssignment(code, label, "", "", "", 0.0, CovenantAssignmentStatus.OPEN);
    }
}
