package com.acme.finance.revrec.schedule.group;

public final class ScheduleBundles {
    private ScheduleBundles() {}

    /** Starts a schedule bundle in status created. */
    public static ScheduleBundle newScheduleBundle(String code, String title) {
        return new ScheduleBundle(code, title, 0, "", "", false, 0.0, false, 0.0, "", ScheduleBundleStatus.CREATED);
    }
}
