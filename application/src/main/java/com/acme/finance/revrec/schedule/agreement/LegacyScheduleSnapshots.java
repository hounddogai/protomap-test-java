package com.acme.finance.revrec.schedule.agreement;

public final class LegacyScheduleSnapshots {
    private LegacyScheduleSnapshots() {}

    /** Starts a legacy schedule snapshot in status new. */
    public static LegacyScheduleSnapshot newLegacyScheduleSnapshot(String code, String title) {
        return new LegacyScheduleSnapshot(
                code,
                title,
                "",
                "",
                false,
                0.0,
                0.0,
                0.0,
                "",
                "",
                LegacyScheduleSnapshotStatus.NEW);
    }
}
