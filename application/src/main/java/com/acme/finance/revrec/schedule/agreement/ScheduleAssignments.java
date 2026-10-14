package com.acme.finance.revrec.schedule.agreement;

import java.util.ArrayList;

public final class ScheduleAssignments {
    private ScheduleAssignments() {}

    /** Starts a schedule assignment in status open. */
    public static ScheduleAssignment newScheduleAssignment(String code, String label) {
        return new ScheduleAssignment(
                code,
                label,
                0,
                false,
                "",
                new ArrayList<>(),
                "",
                "",
                0,
                0,
                ScheduleAssignmentStatus.OPEN);
    }
}
