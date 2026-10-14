package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingSweepForecastEngines {
    private RollingSweepForecastEngines() {}

    public static RollingSweepForecastEngine defaultRollingSweepForecastEngine(Registry flags) {
        return new RollingSweepForecastEngine(
                new ArrayList<>(List.of(
                        new RollingSweepForecastEndsAtOffsetAdjuster(1.07),
                        new FlaggedRollingSweepForecastAdjuster(flags, "rolling-sweep-forecast-scheduled", 2.7),
                        new RoundingRollingSweepForecastAdjuster(5.0),
                        new TieredRollingSweepForecastAdjuster(
                                new ArrayList<>(List.of(693.0, 1255.0, 5039.0, 8814.0)),
                                new ArrayList<>(List.of(1.15, 1.05, 1.16, 1.19))),
                        new MinimumRollingSweepForecastAdjuster(19.6))),
                new ArrayList<>(),
                4.7,
                69262.4);
    }
}
