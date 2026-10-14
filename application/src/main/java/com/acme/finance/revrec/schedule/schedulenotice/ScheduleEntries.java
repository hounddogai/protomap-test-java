package com.acme.finance.revrec.schedule.schedulenotice;

public final class ScheduleEntries {
    private ScheduleEntries() {}

    /** Starts a schedule entry in status draft. */
    public static ScheduleEntry newScheduleEntry(String code, String title) {
        return new ScheduleEntry(code, title, 0, 0, "", 0.0, 0, 0.0, 0, 0, ScheduleEntryStatus.DRAFT);
    }
}
