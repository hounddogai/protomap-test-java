package com.acme.finance.revrec.schedule.item;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleItemEngines {
    private ScheduleItemEngines() {}

    public static ScheduleItemEngine defaultScheduleItemEngine() {
        return new ScheduleItemEngine(
                new ArrayList<>(List.of(
                        new MinimumScheduleItemAdjuster(7.7),
                        new PercentScheduleItemAdjuster(3.2),
                        new CapScheduleItemAdjuster(11745.0),
                        new ScheduleItemDurationMinutesOffsetAdjuster(0.62))),
                new ArrayList<>(),
                1.6,
                34031.1);
    }
}
