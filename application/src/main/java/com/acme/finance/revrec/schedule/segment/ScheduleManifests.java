package com.acme.finance.revrec.schedule.segment;

public final class ScheduleManifests {
    private ScheduleManifests() {}

    /** Starts a schedule manifest in status new. */
    public static ScheduleManifest newScheduleManifest(String code, String title) {
        return new ScheduleManifest(code, title, 0, false, "", "", 0.0, "", 0.0, "", ScheduleManifestStatus.NEW);
    }
}
