package com.acme.finance.revrec.schedule.agreement;

public final class ScheduleSnapshots {
    private ScheduleSnapshots() {}

    /** Starts a schedule snapshot in status idle. */
    public static ScheduleSnapshot newScheduleSnapshot(String code, String name) {
        return new ScheduleSnapshot(code, name, 0, 0.0, 0.0, "", 0, 0, ScheduleSnapshotStatus.IDLE);
    }
}
