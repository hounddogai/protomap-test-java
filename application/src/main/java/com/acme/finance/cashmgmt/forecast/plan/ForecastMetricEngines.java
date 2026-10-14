package com.acme.finance.cashmgmt.forecast.plan;

import java.util.ArrayList;
import java.util.List;

public final class ForecastMetricEngines {
    private ForecastMetricEngines() {}

    public static ForecastMetricEngine defaultForecastMetricEngine() {
        return new ForecastMetricEngine(
                new ArrayList<>(List.of(
                        new MinimumForecastMetricAdjuster(45.9),
                        new PercentForecastMetricAdjuster(-19.1),
                        new RoundingForecastMetricAdjuster(1.0),
                        new TieredForecastMetricAdjuster(
                                new ArrayList<>(List.of(5358.0, 7850.0, 8829.0)),
                                new ArrayList<>(List.of(1.13, 1.06, 0.98))))),
                new ArrayList<>(),
                4.7,
                82256.8);
    }
}
