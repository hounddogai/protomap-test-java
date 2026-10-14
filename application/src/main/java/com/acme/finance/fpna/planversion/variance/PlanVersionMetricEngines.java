package com.acme.finance.fpna.planversion.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionMetricEngines {
    private PlanVersionMetricEngines() {}

    public static PlanVersionMetricEngine defaultPlanVersionMetricEngine() {
        return new PlanVersionMetricEngine(
                new ArrayList<>(List.of(
                        new PercentPlanVersionMetricAdjuster(22.4),
                        new RoundingPlanVersionMetricAdjuster(0.05),
                        new RegionPlanVersionMetricAdjuster(new HashMap<>(Map.of("west", 1.1, "north", 1.32, "central", 0.98))))),
                new ArrayList<>(),
                1.6,
                99523.7);
    }
}
