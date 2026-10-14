package com.acme.finance.regreport.filing.filingcheckpoint;

public final class CappedFilingAssignments {
    private CappedFilingAssignments() {}

    /** Starts a capped filing assignment in status new. */
    public static CappedFilingAssignment newCappedFilingAssignment(String code, String name) {
        return new CappedFilingAssignment(code, name, 0, 0.0, "", "", 0, "", 0.0, CappedFilingAssignmentStatus.NEW);
    }
}
