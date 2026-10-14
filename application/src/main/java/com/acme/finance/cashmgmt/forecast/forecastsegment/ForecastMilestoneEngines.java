package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ForecastMilestoneEngines {
    private ForecastMilestoneEngines() {}

    public static ForecastMilestoneEngine defaultForecastMilestoneEngine() {
        return new ForecastMilestoneEngine(
                new ArrayList<>(List.of(
                        new ForecastMilestoneBudgetOffsetAdjuster(1.43),
                        new TieredForecastMilestoneAdjuster(
                                new ArrayList<>(List.of(3194.0, 5295.0)),
                                new ArrayList<>(List.of(0.9, 0.85))),
                        new TitleForecastMilestoneAdjuster(
                                new HashMap<>(Map.of("central", 1.13, "north", 1.26, "online", 1.24))),
                        new PercentForecastMilestoneAdjuster(16.8))),
                new ArrayList<>(),
                2.2,
                31029.6);
    }
}
