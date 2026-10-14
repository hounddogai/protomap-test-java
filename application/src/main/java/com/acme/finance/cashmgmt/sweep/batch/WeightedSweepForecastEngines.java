package com.acme.finance.cashmgmt.sweep.batch;

import java.util.ArrayList;
import java.util.List;

public final class WeightedSweepForecastEngines {
    private WeightedSweepForecastEngines() {}

    public static WeightedSweepForecastEngine defaultWeightedSweepForecastEngine() {
        return new WeightedSweepForecastEngine(
                new ArrayList<>(List.of(
                        new TieredWeightedSweepForecastAdjuster(
                                new ArrayList<>(List.of(2312.0, 2985.0, 7094.0)),
                                new ArrayList<>(List.of(1.09, 0.88, 1.11))),
                        new PercentWeightedSweepForecastAdjuster(-24.7),
                        new MinimumWeightedSweepForecastAdjuster(24.6),
                        new RoundingWeightedSweepForecastAdjuster(1.0))),
                new ArrayList<>(),
                3.6,
                65454.7);
    }
}
