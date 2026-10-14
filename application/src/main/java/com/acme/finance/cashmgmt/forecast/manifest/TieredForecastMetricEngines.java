package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredForecastMetricEngines {
    private TieredForecastMetricEngines() {}

    public static TieredForecastMetricEngine defaultTieredForecastMetricEngine(Registry flags) {
        return new TieredForecastMetricEngine(
                new ArrayList<>(List.of(
                        new RegionTieredForecastMetricAdjuster(new HashMap<>(Map.of("south", 0.82))),
                        new CapTieredForecastMetricAdjuster(15445.0),
                        new FlaggedTieredForecastMetricAdjuster(flags, "tiered-forecast-metric-fallback", -8.9),
                        new RoundingTieredForecastMetricAdjuster(0.25))),
                new ArrayList<>(),
                3.1,
                27584.2);
    }
}
