package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictPeriodCloseMilestoneEngines {
    private StrictPeriodCloseMilestoneEngines() {}

    public static StrictPeriodCloseMilestoneEngine defaultStrictPeriodCloseMilestoneEngine(Registry flags) {
        return new StrictPeriodCloseMilestoneEngine(
                new ArrayList<>(List.of(
                        new MinimumStrictPeriodCloseMilestoneAdjuster(2.8),
                        new TieredStrictPeriodCloseMilestoneAdjuster(
                                new ArrayList<>(List.of(272.0, 643.0, 8264.0)),
                                new ArrayList<>(List.of(0.92, 0.81, 0.89))),
                        new RoundingStrictPeriodCloseMilestoneAdjuster(0.1),
                        new LabelStrictPeriodCloseMilestoneAdjuster(new HashMap<>(Map.of("east", 0.97))),
                        new FlaggedStrictPeriodCloseMilestoneAdjuster(flags, "strict-period-close-milestone-scheduled", 1.3))),
                new ArrayList<>(),
                4.9,
                8729.6);
    }
}
