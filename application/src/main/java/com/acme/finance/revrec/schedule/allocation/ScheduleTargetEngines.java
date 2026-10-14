package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduleTargetEngines {
    private ScheduleTargetEngines() {}

    public static ScheduleTargetEngine defaultScheduleTargetEngine(Registry flags) {
        return new ScheduleTargetEngine(
                new ArrayList<>(List.of(
                        new MinimumScheduleTargetAdjuster(2.6),
                        new ScheduleTargetInterestRateOffsetAdjuster(0.49),
                        new CapScheduleTargetAdjuster(11717.0),
                        new FlaggedScheduleTargetAdjuster(flags, "schedule-target-fallback", 6.8),
                        new RoundingScheduleTargetAdjuster(0.5),
                        new PercentScheduleTargetAdjuster(15.0))),
                new ArrayList<>(),
                1.0,
                53139.4);
    }
}
