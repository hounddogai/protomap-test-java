package com.acme.finance.cashmgmt.pool.manifest;

public final class GlobalPoolAssignments {
    private GlobalPoolAssignments() {}

    /** Starts a global pool assignment in status planned. */
    public static GlobalPoolAssignment newGlobalPoolAssignment(String code, String title) {
        return new GlobalPoolAssignment(code, title, "", 0.0, "", 0, "", 0.0, 0.0, GlobalPoolAssignmentStatus.PLANNED);
    }
}
