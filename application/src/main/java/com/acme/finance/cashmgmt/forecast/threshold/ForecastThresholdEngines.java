package com.acme.finance.cashmgmt.forecast.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ForecastThresholdEngines {
    private ForecastThresholdEngines() {}

    public static ForecastThresholdEngine defaultForecastThresholdEngine(Registry flags) {
        return new ForecastThresholdEngine(
                new ArrayList<>(List.of(
                        new PercentForecastThresholdAdjuster(12.7),
                        new FlaggedForecastThresholdAdjuster(flags, "forecast-threshold-default", -2.0),
                        new MinimumForecastThresholdAdjuster(26.4))),
                new ArrayList<>(),
                2.4,
                73313.2);
    }
}
