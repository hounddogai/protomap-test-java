package com.acme.finance.revrec.schedule.claim;

public final class ScheduledScheduleAssignments {
    private ScheduledScheduleAssignments() {}

    /** Starts a scheduled schedule assignment in status draft. */
    public static ScheduledScheduleAssignment newScheduledScheduleAssignment(String code, String name) {
        return new ScheduledScheduleAssignment(code, name, "", 0, "", ScheduledScheduleAssignmentStatus.DRAFT);
    }
}
