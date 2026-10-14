package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduleTierEngines {
    private ScheduleTierEngines() {}

    public static ScheduleTierEngine defaultScheduleTierEngine(Registry flags) {
        return new ScheduleTierEngine(
                new ArrayList<>(List.of(
                        new FlaggedScheduleTierAdjuster(flags, "schedule-tier-manual", -8.3),
                        new MinimumScheduleTierAdjuster(47.1),
                        new PercentScheduleTierAdjuster(-5.2),
                        new ScheduleTierMinimumOffsetAdjuster(0.11),
                        new TieredScheduleTierAdjuster(
                                new ArrayList<>(List.of(2009.0, 8844.0, 9825.0)),
                                new ArrayList<>(List.of(0.81, 0.81, 1.0))))),
                new ArrayList<>(),
                0.5,
                35641.0);
    }
}
