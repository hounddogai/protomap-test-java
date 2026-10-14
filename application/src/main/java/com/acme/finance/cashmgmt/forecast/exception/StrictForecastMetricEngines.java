package com.acme.finance.cashmgmt.forecast.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictForecastMetricEngines {
    private StrictForecastMetricEngines() {}

    public static StrictForecastMetricEngine defaultStrictForecastMetricEngine() {
        return new StrictForecastMetricEngine(
                new ArrayList<>(List.of(
                        new RoundingStrictForecastMetricAdjuster(0.25),
                        new CapStrictForecastMetricAdjuster(16782.0),
                        new TitleStrictForecastMetricAdjuster(new HashMap<>(Map.of("west", 1.22, "north", 1.14, "east", 0.7))),
                        new TieredStrictForecastMetricAdjuster(
                                new ArrayList<>(List.of(3348.0, 4345.0)),
                                new ArrayList<>(List.of(0.81, 1.15))))),
                new ArrayList<>(),
                3.3,
                15611.5);
    }
}
