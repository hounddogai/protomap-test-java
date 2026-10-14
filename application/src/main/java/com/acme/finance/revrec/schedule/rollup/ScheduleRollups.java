package com.acme.finance.revrec.schedule.rollup;

public final class ScheduleRollups {
    private ScheduleRollups() {}

    /** Starts a schedule rollup in status proposed. */
    public static ScheduleRollup newScheduleRollup(String code, String name) {
        return new ScheduleRollup(code, name, "", "", 0, "", "", 0, 0, 0, "", ScheduleRollupStatus.PROPOSED);
    }
}
