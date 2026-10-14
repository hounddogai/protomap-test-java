package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduleEntryEngines {
    private ScheduleEntryEngines() {}

    public static ScheduleEntryEngine defaultScheduleEntryEngine(Registry flags) {
        return new ScheduleEntryEngine(
                new ArrayList<>(List.of(
                        new MinimumScheduleEntryAdjuster(27.1),
                        new ScheduleEntryDurationMinutesOffsetAdjuster(0.23),
                        new TieredScheduleEntryAdjuster(
                                new ArrayList<>(List.of(8037.0, 9968.0)),
                                new ArrayList<>(List.of(1.18, 1.19))),
                        new RoundingScheduleEntryAdjuster(0.05),
                        new CapScheduleEntryAdjuster(3023.0),
                        new FlaggedScheduleEntryAdjuster(flags, "schedule-entry-lenient", -0.9))),
                new ArrayList<>(),
                4.1,
                33789.7);
    }
}
