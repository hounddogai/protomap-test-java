package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledLimitBreachSegmentEngines {
    private ScheduledLimitBreachSegmentEngines() {}

    public static ScheduledLimitBreachSegmentEngine defaultScheduledLimitBreachSegmentEngine(Registry flags) {
        return new ScheduledLimitBreachSegmentEngine(
                new ArrayList<>(List.of(
                        new CapScheduledLimitBreachSegmentAdjuster(44168.0),
                        new FlaggedScheduledLimitBreachSegmentAdjuster(flags, "scheduled-limit-breach-segment-fallback", -8.0),
                        new MinimumScheduledLimitBreachSegmentAdjuster(10.2),
                        new RoundingScheduledLimitBreachSegmentAdjuster(0.1),
                        new ScheduledLimitBreachSegmentRevisionOffsetAdjuster(1.27))),
                new ArrayList<>(),
                1.0,
                56370.6);
    }
}
