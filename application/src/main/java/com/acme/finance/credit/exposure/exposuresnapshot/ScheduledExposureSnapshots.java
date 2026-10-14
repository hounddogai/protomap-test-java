package com.acme.finance.credit.exposure.exposuresnapshot;

public final class ScheduledExposureSnapshots {
    private ScheduledExposureSnapshots() {}

    /** Starts a scheduled exposure snapshot in status created. */
    public static ScheduledExposureSnapshot newScheduledExposureSnapshot(String code, String title) {
        return new ScheduledExposureSnapshot(
                code,
                title,
                0,
                "",
                0,
                0.0,
                0.0,
                "",
                ScheduledExposureSnapshotStatus.CREATED);
    }
}
