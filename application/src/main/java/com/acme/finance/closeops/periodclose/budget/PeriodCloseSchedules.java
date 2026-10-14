package com.acme.finance.closeops.periodclose.budget;

import java.util.ArrayList;
import java.util.HashMap;

public final class PeriodCloseSchedules {
    private PeriodCloseSchedules() {}

    /** Starts a period close schedule in status created. */
    public static PeriodCloseSchedule newPeriodCloseSchedule(String code, String name) {
        return new PeriodCloseSchedule(
                code,
                name,
                new ArrayList<>(),
                0.0,
                false,
                "",
                0,
                false,
                0,
                new HashMap<>(),
                0.0,
                PeriodCloseScheduleStatus.CREATED);
    }
}
