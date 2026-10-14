package com.acme.finance.revrec.schedule.allocation;

public final class AdaptiveScheduleAssignments {
    private AdaptiveScheduleAssignments() {}

    /** Starts a adaptive schedule assignment in status new. */
    public static AdaptiveScheduleAssignment newAdaptiveScheduleAssignment(String code, String title) {
        return new AdaptiveScheduleAssignment(code, title, 0, 0.0, 0, AdaptiveScheduleAssignmentStatus.NEW);
    }
}
