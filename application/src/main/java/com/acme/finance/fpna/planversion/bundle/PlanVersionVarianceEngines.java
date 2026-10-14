package com.acme.finance.fpna.planversion.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionVarianceEngines {
    private PlanVersionVarianceEngines() {}

    public static PlanVersionVarianceEngine defaultPlanVersionVarianceEngine() {
        return new PlanVersionVarianceEngine(
                new ArrayList<>(List.of(
                        new CategoryPlanVersionVarianceAdjuster(
                                new HashMap<>(Map.of("east", 1.07, "online", 1.03, "south", 1.06))),
                        new PercentPlanVersionVarianceAdjuster(20.8),
                        new MinimumPlanVersionVarianceAdjuster(7.5),
                        new RoundingPlanVersionVarianceAdjuster(0.1),
                        new TieredPlanVersionVarianceAdjuster(
                                new ArrayList<>(List.of(2253.0, 2806.0, 6412.0, 7414.0)),
                                new ArrayList<>(List.of(0.85, 0.88, 1.05, 0.94))))),
                new ArrayList<>(),
                2.4,
                60977.1);
    }
}
