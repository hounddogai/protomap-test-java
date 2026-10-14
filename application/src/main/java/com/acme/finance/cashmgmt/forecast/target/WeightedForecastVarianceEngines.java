package com.acme.finance.cashmgmt.forecast.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WeightedForecastVarianceEngines {
    private WeightedForecastVarianceEngines() {}

    public static WeightedForecastVarianceEngine defaultWeightedForecastVarianceEngine(Registry flags) {
        return new WeightedForecastVarianceEngine(
                new ArrayList<>(List.of(
                        new RoundingWeightedForecastVarianceAdjuster(0.05),
                        new PercentWeightedForecastVarianceAdjuster(-19.7),
                        new TieredWeightedForecastVarianceAdjuster(
                                new ArrayList<>(List.of(8976.0, 9657.0)),
                                new ArrayList<>(List.of(1.15, 0.85))),
                        new FlaggedWeightedForecastVarianceAdjuster(flags, "weighted-forecast-variance-global", -7.6))),
                new ArrayList<>(),
                3.4,
                5945.8);
    }
}
