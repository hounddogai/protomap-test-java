package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledPlanVersionRequestEngines {
    private ScheduledPlanVersionRequestEngines() {}

    public static ScheduledPlanVersionRequestEngine defaultScheduledPlanVersionRequestEngine(Registry flags) {
        return new ScheduledPlanVersionRequestEngine(
                new ArrayList<>(List.of(
                        new FlaggedScheduledPlanVersionRequestAdjuster(flags, "scheduled-plan-version-request-capped", -4.0),
                        new MinimumScheduledPlanVersionRequestAdjuster(26.6),
                        new RoundingScheduledPlanVersionRequestAdjuster(0.25),
                        new SourceScheduledPlanVersionRequestAdjuster(
                                new HashMap<>(Map.of("east", 1.26, "central", 0.92, "west", 1.24))),
                        new PercentScheduledPlanVersionRequestAdjuster(0.7),
                        new ScheduledPlanVersionRequestDiscountOffsetAdjuster(0.21))),
                new ArrayList<>(),
                1.3,
                90729.5);
    }
}
