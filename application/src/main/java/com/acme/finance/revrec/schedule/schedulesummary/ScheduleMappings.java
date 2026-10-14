package com.acme.finance.revrec.schedule.schedulesummary;

public final class ScheduleMappings {
    private ScheduleMappings() {}

    /** Starts a schedule mapping in status new. */
    public static ScheduleMapping newScheduleMapping(String code, String title) {
        return new ScheduleMapping(code, title, "", 0, false, 0.0, 0, ScheduleMappingStatus.NEW);
    }
}
