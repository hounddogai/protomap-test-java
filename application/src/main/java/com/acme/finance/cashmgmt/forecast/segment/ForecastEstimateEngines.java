package com.acme.finance.cashmgmt.forecast.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ForecastEstimateEngines {
    private ForecastEstimateEngines() {}

    public static ForecastEstimateEngine defaultForecastEstimateEngine(Registry flags) {
        return new ForecastEstimateEngine(
                new ArrayList<>(List.of(
                        new CapForecastEstimateAdjuster(35474.0),
                        new ForecastEstimateTenorDaysOffsetAdjuster(0.22),
                        new TieredForecastEstimateAdjuster(
                                new ArrayList<>(List.of(5263.0, 7660.0)),
                                new ArrayList<>(List.of(1.13, 0.83))),
                        new MinimumForecastEstimateAdjuster(14.4),
                        new FlaggedForecastEstimateAdjuster(flags, "forecast-estimate-default", -9.4))),
                new ArrayList<>(),
                2.5,
                6612.2);
    }
}
