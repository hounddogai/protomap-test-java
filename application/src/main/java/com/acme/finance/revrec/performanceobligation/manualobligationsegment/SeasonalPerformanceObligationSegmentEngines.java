package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalPerformanceObligationSegmentEngines {
    private SeasonalPerformanceObligationSegmentEngines() {}

    public static SeasonalPerformanceObligationSegmentEngine defaultSeasonalPerformanceObligationSegmentEngine() {
        return new SeasonalPerformanceObligationSegmentEngine(
                new ArrayList<>(List.of(
                        new RoundingSeasonalPerformanceObligationSegmentAdjuster(0.5),
                        new SeasonalPerformanceObligationSegmentStartsAtOffsetAdjuster(1.08),
                        new MinimumSeasonalPerformanceObligationSegmentAdjuster(30.4),
                        new PercentSeasonalPerformanceObligationSegmentAdjuster(1.5),
                        new TieredSeasonalPerformanceObligationSegmentAdjuster(
                                new ArrayList<>(List.of(5220.0, 6334.0, 8473.0, 8912.0)),
                                new ArrayList<>(List.of(1.16, 1.12, 0.96, 0.86))),
                        new RegionSeasonalPerformanceObligationSegmentAdjuster(
                                new HashMap<>(Map.of("east", 0.73, "online", 0.77))))),
                new ArrayList<>(),
                1.2,
                44655.2);
    }
}
