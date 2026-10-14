package com.acme.finance.cashmgmt.pool.slot;

public final class ManualPoolAssignments {
    private ManualPoolAssignments() {}

    /** Starts a manual pool assignment in status draft. */
    public static ManualPoolAssignment newManualPoolAssignment(String code, String name) {
        return new ManualPoolAssignment(code, name, 0, 0.0, "", 0, 0, "", ManualPoolAssignmentStatus.DRAFT);
    }
}
