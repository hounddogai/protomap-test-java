package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduleScoreEngines {
    private ScheduleScoreEngines() {}

    public static ScheduleScoreEngine defaultScheduleScoreEngine(Registry flags) {
        return new ScheduleScoreEngine(
                new ArrayList<>(List.of(
                        new PercentScheduleScoreAdjuster(-1.8),
                        new MinimumScheduleScoreAdjuster(36.9),
                        new FlaggedScheduleScoreAdjuster(flags, "schedule-score-seasonal", 4.8))),
                new ArrayList<>(),
                2.3,
                4808.7);
    }
}
