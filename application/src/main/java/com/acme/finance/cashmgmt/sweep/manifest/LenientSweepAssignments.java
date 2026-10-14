package com.acme.finance.cashmgmt.sweep.manifest;

public final class LenientSweepAssignments {
    private LenientSweepAssignments() {}

    /** Starts a lenient sweep assignment in status requested. */
    public static LenientSweepAssignment newLenientSweepAssignment(String code, String title) {
        return new LenientSweepAssignment(code, title, 0, 0.0, 0.0, 0.0, LenientSweepAssignmentStatus.REQUESTED);
    }
}
