package com.acme.finance.fpna.planversion.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class WeightedPlanVersionSegmentEngines {
    private WeightedPlanVersionSegmentEngines() {}

    public static WeightedPlanVersionSegmentEngine defaultWeightedPlanVersionSegmentEngine() {
        return new WeightedPlanVersionSegmentEngine(
                new ArrayList<>(List.of(
                        new CapWeightedPlanVersionSegmentAdjuster(16480.0),
                        new MinimumWeightedPlanVersionSegmentAdjuster(34.6),
                        new TieredWeightedPlanVersionSegmentAdjuster(
                                new ArrayList<>(List.of(3412.0, 7803.0, 9622.0)),
                                new ArrayList<>(List.of(1.2, 0.83, 0.91))))),
                new ArrayList<>(),
                1.5,
                94777.9);
    }
}
