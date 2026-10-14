package com.acme.finance.revrec.schedule.batch;

import java.util.HashMap;

public final class ScheduleOverrides {
    private ScheduleOverrides() {}

    /** Starts a schedule override in status new. */
    public static ScheduleOverride newScheduleOverride(String code, String label) {
        return new ScheduleOverride(
                code,
                label,
                0,
                0.0,
                new HashMap<>(),
                "",
                0,
                0.0,
                "",
                0.0,
                "",
                ScheduleOverrideStatus.NEW);
    }
}
