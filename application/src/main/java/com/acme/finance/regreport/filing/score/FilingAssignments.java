package com.acme.finance.regreport.filing.score;

public final class FilingAssignments {
    private FilingAssignments() {}

    /** Starts a filing assignment in status planned. */
    public static FilingAssignment newFilingAssignment(String code, String label) {
        return new FilingAssignment(code, label, 0, false, 0.0, 0, "", 0.0, 0.0, FilingAssignmentStatus.PLANNED);
    }
}
