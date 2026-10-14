package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public final class WeightedEliminationVarianceEngines {
    private WeightedEliminationVarianceEngines() {}

    public static WeightedEliminationVarianceEngine defaultWeightedEliminationVarianceEngine() {
        return new WeightedEliminationVarianceEngine(
                new ArrayList<>(List.of(
                        new TieredWeightedEliminationVarianceAdjuster(
                                new ArrayList<>(List.of(2447.0, 5065.0, 6382.0, 9645.0)),
                                new ArrayList<>(List.of(0.9, 0.96, 1.17, 0.93))),
                        new RoundingWeightedEliminationVarianceAdjuster(5.0),
                        new MinimumWeightedEliminationVarianceAdjuster(16.9))),
                new ArrayList<>(),
                2.5,
                15523.7);
    }
}
