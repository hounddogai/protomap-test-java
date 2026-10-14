package com.acme.finance.cashmgmt.pool.budget;

public final class PoolAssignments {
    private PoolAssignments() {}

    /** Starts a pool assignment in status proposed. */
    public static PoolAssignment newPoolAssignment(String code, String label) {
        return new PoolAssignment(code, label, "", 0, 0.0, "", "", PoolAssignmentStatus.PROPOSED);
    }
}
