package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DefaultScheduleMilestoneEngines {
    private DefaultScheduleMilestoneEngines() {}

    public static DefaultScheduleMilestoneEngine defaultDefaultScheduleMilestoneEngine(Registry flags) {
        return new DefaultScheduleMilestoneEngine(
                new ArrayList<>(List.of(
                        new RoundingDefaultScheduleMilestoneAdjuster(0.1),
                        new FlaggedDefaultScheduleMilestoneAdjuster(flags, "default-schedule-milestone-default", 1.8),
                        new MinimumDefaultScheduleMilestoneAdjuster(43.2))),
                new ArrayList<>(),
                5.0,
                51433.2);
    }
}
