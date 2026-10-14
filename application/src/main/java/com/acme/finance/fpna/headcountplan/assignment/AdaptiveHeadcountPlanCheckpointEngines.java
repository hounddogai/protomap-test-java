package com.acme.finance.fpna.headcountplan.assignment;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveHeadcountPlanCheckpointEngines {
    private AdaptiveHeadcountPlanCheckpointEngines() {}

    public static AdaptiveHeadcountPlanCheckpointEngine defaultAdaptiveHeadcountPlanCheckpointEngine() {
        return new AdaptiveHeadcountPlanCheckpointEngine(
                new ArrayList<>(List.of(
                        new TieredAdaptiveHeadcountPlanCheckpointAdjuster(
                                new ArrayList<>(List.of(1032.0, 1478.0, 3406.0, 6686.0)),
                                new ArrayList<>(List.of(0.87, 0.85, 1.06, 1.1))),
                        new PercentAdaptiveHeadcountPlanCheckpointAdjuster(7.5),
                        new RoundingAdaptiveHeadcountPlanCheckpointAdjuster(0.5))),
                new ArrayList<>(),
                4.8,
                99483.9);
    }
}
