package com.acme.finance.revrec.schedule.group;

public final class ScheduleCheckpoints {
    private ScheduleCheckpoints() {}

    /** Starts a schedule checkpoint in status proposed. */
    public static ScheduleCheckpoint newScheduleCheckpoint(String code, String label) {
        return new ScheduleCheckpoint(code, label, "", 0, 0.0, false, 0, 0, ScheduleCheckpointStatus.PROPOSED);
    }
}
