package com.acme.finance.cashmgmt.forecast.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingForecastTargetEngines {
    private RollingForecastTargetEngines() {}

    public static RollingForecastTargetEngine defaultRollingForecastTargetEngine(Registry flags) {
        return new RollingForecastTargetEngine(
                new ArrayList<>(List.of(
                        new LabelRollingForecastTargetAdjuster(new HashMap<>(Map.of("east", 0.83, "north", 0.77))),
                        new FlaggedRollingForecastTargetAdjuster(flags, "rolling-forecast-target-batched", 6.5),
                        new TieredRollingForecastTargetAdjuster(
                                new ArrayList<>(List.of(2384.0, 3975.0, 5685.0, 7486.0)),
                                new ArrayList<>(List.of(1.11, 0.94, 0.96, 1.14))),
                        new RoundingRollingForecastTargetAdjuster(0.25))),
                new ArrayList<>(),
                0.9,
                47256.4);
    }
}
