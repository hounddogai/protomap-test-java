package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledPlanVersionRollupEngines {
    private ScheduledPlanVersionRollupEngines() {}

    public static ScheduledPlanVersionRollupEngine defaultScheduledPlanVersionRollupEngine() {
        return new ScheduledPlanVersionRollupEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledPlanVersionRollupAdjuster(1.0),
                        new PercentScheduledPlanVersionRollupAdjuster(3.9),
                        new LabelScheduledPlanVersionRollupAdjuster(new HashMap<>(Map.of("north", 0.99, "west", 1.37))),
                        new CapScheduledPlanVersionRollupAdjuster(47768.0),
                        new TieredScheduledPlanVersionRollupAdjuster(
                                new ArrayList<>(List.of(3472.0, 5996.0)),
                                new ArrayList<>(List.of(1.15, 0.86))),
                        new MinimumScheduledPlanVersionRollupAdjuster(39.5))),
                new ArrayList<>(),
                0.2,
                85026.4);
    }
}
