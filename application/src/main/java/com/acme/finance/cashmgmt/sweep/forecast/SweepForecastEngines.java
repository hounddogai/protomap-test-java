package com.acme.finance.cashmgmt.sweep.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepForecastEngines {
    private SweepForecastEngines() {}

    public static SweepForecastEngine defaultSweepForecastEngine() {
        return new SweepForecastEngine(
                new ArrayList<>(List.of(
                        new SweepForecastCostOffsetAdjuster(1.19),
                        new CapSweepForecastAdjuster(30446.0),
                        new TieredSweepForecastAdjuster(
                                new ArrayList<>(List.of(147.0, 4963.0, 6666.0)),
                                new ArrayList<>(List.of(1.19, 0.92, 0.93))),
                        new TitleSweepForecastAdjuster(new HashMap<>(Map.of("west", 1.05))))),
                new ArrayList<>(),
                0.4,
                6890.9);
    }
}
