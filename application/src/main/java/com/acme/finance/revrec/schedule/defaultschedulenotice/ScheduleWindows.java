package com.acme.finance.revrec.schedule.defaultschedulenotice;

public final class ScheduleWindows {
    private ScheduleWindows() {}

    /** Starts a schedule window in status created. */
    public static ScheduleWindow newScheduleWindow(String code, String title) {
        return new ScheduleWindow(code, title, 0.0, 0.0, "", 0, 0.0, "", 0, ScheduleWindowStatus.CREATED);
    }
}
