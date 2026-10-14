package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.ArrayList;

public final class SweepAssignments {
    private SweepAssignments() {}

    /** Starts a sweep assignment in status new. */
    public static SweepAssignment newSweepAssignment(String code, String title) {
        return new SweepAssignment(
                code,
                title,
                "",
                new ArrayList<>(),
                0.0,
                0,
                "",
                false,
                0.0,
                SweepAssignmentStatus.NEW);
    }
}
