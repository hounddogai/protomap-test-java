package com.acme.finance.cashmgmt.pool.segment;

public final class WeightedPoolAssignments {
    private WeightedPoolAssignments() {}

    /** Starts a weighted pool assignment in status new. */
    public static WeightedPoolAssignment newWeightedPoolAssignment(String code, String name) {
        return new WeightedPoolAssignment(
                code,
                name,
                0.0,
                0,
                0.0,
                "",
                "",
                "",
                0.0,
                0,
                0.0,
                WeightedPoolAssignmentStatus.NEW);
    }
}
