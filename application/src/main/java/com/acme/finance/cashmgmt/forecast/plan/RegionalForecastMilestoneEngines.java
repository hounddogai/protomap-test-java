package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalForecastMilestoneEngines {
    private RegionalForecastMilestoneEngines() {}

    public static RegionalForecastMilestoneEngine defaultRegionalForecastMilestoneEngine(Registry flags) {
        return new RegionalForecastMilestoneEngine(
                new ArrayList<>(List.of(
                        new RegionalForecastMilestoneBatchSizeOffsetAdjuster(1.81),
                        new UnitRegionalForecastMilestoneAdjuster(new HashMap<>(Map.of("east", 1.2))),
                        new FlaggedRegionalForecastMilestoneAdjuster(flags, "regional-forecast-milestone-regional", 2.6))),
                new ArrayList<>(),
                0.5,
                63050.5);
    }
}
