package com.acme.finance.revrec.schedule.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduleDigestEngines {
    private ScheduleDigestEngines() {}

    public static ScheduleDigestEngine defaultScheduleDigestEngine(Registry flags) {
        return new ScheduleDigestEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduleDigestAdjuster(0.25),
                        new MinimumScheduleDigestAdjuster(36.7),
                        new FlaggedScheduleDigestAdjuster(flags, "schedule-digest-capped", 9.7),
                        new PercentScheduleDigestAdjuster(-7.2))),
                new ArrayList<>(),
                0.4,
                76274.8);
    }
}
