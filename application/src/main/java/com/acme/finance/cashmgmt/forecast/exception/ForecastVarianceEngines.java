package com.acme.finance.cashmgmt.forecast.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ForecastVarianceEngines {
    private ForecastVarianceEngines() {}

    public static ForecastVarianceEngine defaultForecastVarianceEngine(Registry flags) {
        return new ForecastVarianceEngine(
                new ArrayList<>(List.of(
                        new RoundingForecastVarianceAdjuster(0.05),
                        new UnitForecastVarianceAdjuster(new HashMap<>(Map.of("south", 0.95))),
                        new ForecastVarianceCapacityOffsetAdjuster(1.8),
                        new PercentForecastVarianceAdjuster(16.5),
                        new FlaggedForecastVarianceAdjuster(flags, "forecast-variance-lenient", 6.1),
                        new TieredForecastVarianceAdjuster(
                                new ArrayList<>(List.of(940.0, 2532.0, 4111.0, 5617.0)),
                                new ArrayList<>(List.of(0.82, 0.85, 1.0, 1.13))))),
                new ArrayList<>(),
                2.9,
                52382.2);
    }
}
