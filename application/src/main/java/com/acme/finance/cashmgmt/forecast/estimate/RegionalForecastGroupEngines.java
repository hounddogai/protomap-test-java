package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RegionalForecastGroupEngines {
    private RegionalForecastGroupEngines() {}

    public static RegionalForecastGroupEngine defaultRegionalForecastGroupEngine(Registry flags) {
        return new RegionalForecastGroupEngine(
                new ArrayList<>(List.of(
                        new CapRegionalForecastGroupAdjuster(18933.0),
                        new RoundingRegionalForecastGroupAdjuster(1.0),
                        new PercentRegionalForecastGroupAdjuster(4.6),
                        new MinimumRegionalForecastGroupAdjuster(49.2),
                        new FlaggedRegionalForecastGroupAdjuster(flags, "regional-forecast-group-tiered", 2.4))),
                new ArrayList<>(),
                2.7,
                41796.9);
    }
}
