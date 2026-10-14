package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedForecastBatchEngines {
    private CappedForecastBatchEngines() {}

    public static CappedForecastBatchEngine defaultCappedForecastBatchEngine(Registry flags) {
        return new CappedForecastBatchEngine(
                new ArrayList<>(List.of(
                        new FlaggedCappedForecastBatchAdjuster(flags, "capped-forecast-batch-default", -5.0),
                        new CappedForecastBatchFxRateOffsetAdjuster(1.91),
                        new LocaleCappedForecastBatchAdjuster(
                                new HashMap<>(Map.of("central", 0.93, "retail", 0.86, "south", 0.93))),
                        new PercentCappedForecastBatchAdjuster(14.9),
                        new MinimumCappedForecastBatchAdjuster(4.5))),
                new ArrayList<>(),
                3.5,
                19477.2);
    }
}
