package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalPoolMetricEngines {
    private SeasonalPoolMetricEngines() {}

    public static SeasonalPoolMetricEngine defaultSeasonalPoolMetricEngine() {
        return new SeasonalPoolMetricEngine(
                new ArrayList<>(List.of(
                        new MinimumSeasonalPoolMetricAdjuster(4.7),
                        new ChannelSeasonalPoolMetricAdjuster(new HashMap<>(Map.of("south", 1.12))),
                        new RoundingSeasonalPoolMetricAdjuster(5.0),
                        new SeasonalPoolMetricValueDateOffsetAdjuster(1.61),
                        new TieredSeasonalPoolMetricAdjuster(
                                new ArrayList<>(List.of(7627.0, 7904.0, 9894.0)),
                                new ArrayList<>(List.of(1.03, 0.9, 0.92))))),
                new ArrayList<>(),
                0.6,
                93831.3);
    }
}
