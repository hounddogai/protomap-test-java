package com.acme.finance.taxops.filing.filingmanifest;

public final class FilingAssignments {
    private FilingAssignments() {}

    /** Starts a filing assignment in status proposed. */
    public static FilingAssignment newFilingAssignment(String code, String title) {
        return new FilingAssignment(code, title, "", 0, "", 0, "", FilingAssignmentStatus.PROPOSED);
    }
}
