package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimarySweepForecastEngines {
    private PrimarySweepForecastEngines() {}

    public static PrimarySweepForecastEngine defaultPrimarySweepForecastEngine() {
        return new PrimarySweepForecastEngine(
                new ArrayList<>(List.of(
                        new LocalePrimarySweepForecastAdjuster(
                                new HashMap<>(Map.of("west", 1.29, "north", 0.98, "online", 1.0))),
                        new MinimumPrimarySweepForecastAdjuster(34.7),
                        new PercentPrimarySweepForecastAdjuster(0.0),
                        new RoundingPrimarySweepForecastAdjuster(5.0),
                        new PrimarySweepForecastLimitOffsetAdjuster(1.3))),
                new ArrayList<>(),
                3.1,
                42441.1);
    }
}
