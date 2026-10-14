package com.acme.finance.revrec.schedule.metric;

public final class CappedScheduleBundles {
    private CappedScheduleBundles() {}

    /** Starts a capped schedule bundle in status open. */
    public static CappedScheduleBundle newCappedScheduleBundle(String code, String title) {
        return new CappedScheduleBundle(code, title, "", 0, "", CappedScheduleBundleStatus.OPEN);
    }
}
