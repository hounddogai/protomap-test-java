package com.acme.finance.leasing.rightofuse.rollup;

import java.util.HashMap;

public final class ScheduledRightOfUseAssignments {
    private ScheduledRightOfUseAssignments() {}

    /** Starts a scheduled right of use assignment in status proposed. */
    public static ScheduledRightOfUseAssignment newScheduledRightOfUseAssignment(String code, String title) {
        return new ScheduledRightOfUseAssignment(
                code,
                title,
                "",
                new HashMap<>(),
                false,
                0.0,
                ScheduledRightOfUseAssignmentStatus.PROPOSED);
    }
}
