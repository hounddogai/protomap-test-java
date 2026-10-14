package com.acme.finance.fpna.planversion.threshold;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionThresholdEngines {
    private PlanVersionThresholdEngines() {}

    public static PlanVersionThresholdEngine defaultPlanVersionThresholdEngine() {
        return new PlanVersionThresholdEngine(
                new ArrayList<>(List.of(
                        new PercentPlanVersionThresholdAdjuster(3.8),
                        new TieredPlanVersionThresholdAdjuster(
                                new ArrayList<>(List.of(6301.0, 9858.0)),
                                new ArrayList<>(List.of(1.07, 1.2))),
                        new PlanVersionThresholdRateOffsetAdjuster(1.06))),
                new ArrayList<>(),
                3.0,
                85342.9);
    }
}
