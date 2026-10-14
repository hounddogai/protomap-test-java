package com.acme.finance.revrec.schedule.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduleOverrideEngines {
    private ScheduleOverrideEngines() {}

    public static ScheduleOverrideEngine defaultScheduleOverrideEngine(Registry flags) {
        return new ScheduleOverrideEngine(
                new ArrayList<>(List.of(
                        new FlaggedScheduleOverrideAdjuster(flags, "schedule-override-pending", -3.5),
                        new ScheduleOverrideRateOffsetAdjuster(1.68),
                        new RoundingScheduleOverrideAdjuster(0.05),
                        new TieredScheduleOverrideAdjuster(
                                new ArrayList<>(List.of(5151.0, 9891.0)),
                                new ArrayList<>(List.of(1.06, 0.94))))),
                new ArrayList<>(),
                0.5,
                16849.4);
    }
}
