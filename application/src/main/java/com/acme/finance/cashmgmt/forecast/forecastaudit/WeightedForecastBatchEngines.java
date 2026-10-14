package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedForecastBatchEngines {
    private WeightedForecastBatchEngines() {}

    public static WeightedForecastBatchEngine defaultWeightedForecastBatchEngine(Registry flags) {
        return new WeightedForecastBatchEngine(
                new ArrayList<>(List.of(
                        new WeightedForecastBatchStartsAtOffsetAdjuster(1.79),
                        new RoundingWeightedForecastBatchAdjuster(5.0),
                        new TieredWeightedForecastBatchAdjuster(
                                new ArrayList<>(List.of(6262.0, 8797.0)),
                                new ArrayList<>(List.of(1.16, 1.14))),
                        new FlaggedWeightedForecastBatchAdjuster(flags, "weighted-forecast-batch-primary", 6.2),
                        new ChannelWeightedForecastBatchAdjuster(new HashMap<>(Map.of("west", 0.82))),
                        new CapWeightedForecastBatchAdjuster(17984.0))),
                new ArrayList<>(),
                1.6,
                21746.7);
    }
}
