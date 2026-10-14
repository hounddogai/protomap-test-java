package com.acme.finance.cashmgmt.sweep.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalSweepThresholdEngines {
    private SeasonalSweepThresholdEngines() {}

    public static SeasonalSweepThresholdEngine defaultSeasonalSweepThresholdEngine() {
        return new SeasonalSweepThresholdEngine(
                new ArrayList<>(List.of(
                        new RoundingSeasonalSweepThresholdAdjuster(1.0),
                        new MinimumSeasonalSweepThresholdAdjuster(45.2),
                        new CapSeasonalSweepThresholdAdjuster(38652.0),
                        new CountrySeasonalSweepThresholdAdjuster(
                                new HashMap<>(Map.of("north", 0.91, "online", 1.25, "retail", 1.39))),
                        new TieredSeasonalSweepThresholdAdjuster(
                                new ArrayList<>(List.of(1762.0, 1939.0, 5558.0)),
                                new ArrayList<>(List.of(0.83, 0.83, 0.81))))),
                new ArrayList<>(),
                2.0,
                2599.8);
    }
}
