package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.ArrayList;
import java.util.List;

public final class WeightedForecastCycleEngines {
    private WeightedForecastCycleEngines() {}

    public static WeightedForecastCycleEngine defaultWeightedForecastCycleEngine() {
        return new WeightedForecastCycleEngine(
                new ArrayList<>(List.of(
                        new TieredWeightedForecastCycleAdjuster(
                                new ArrayList<>(List.of(580.0, 4600.0, 7088.0, 8847.0)),
                                new ArrayList<>(List.of(1.03, 0.82, 0.8, 0.92))),
                        new PercentWeightedForecastCycleAdjuster(12.3),
                        new CapWeightedForecastCycleAdjuster(25539.0))),
                new ArrayList<>(),
                1.8,
                26779.8);
    }
}
