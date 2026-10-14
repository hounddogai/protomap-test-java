package com.acme.finance.revrec.schedule.threshold;

public final class ScheduleThresholds {
    private ScheduleThresholds() {}

    /** Starts a schedule threshold in status new. */
    public static ScheduleThreshold newScheduleThreshold(String code, String title) {
        return new ScheduleThreshold(code, title, 0.0, false, 0, 0.0, "", 0, "", "", ScheduleThresholdStatus.NEW);
    }
}
