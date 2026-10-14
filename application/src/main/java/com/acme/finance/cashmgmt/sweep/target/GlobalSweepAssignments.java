package com.acme.finance.cashmgmt.sweep.target;

public final class GlobalSweepAssignments {
    private GlobalSweepAssignments() {}

    /** Starts a global sweep assignment in status proposed. */
    public static GlobalSweepAssignment newGlobalSweepAssignment(String code, String title) {
        return new GlobalSweepAssignment(code, title, "", 0, "", "", 0.0, 0, GlobalSweepAssignmentStatus.PROPOSED);
    }
}
