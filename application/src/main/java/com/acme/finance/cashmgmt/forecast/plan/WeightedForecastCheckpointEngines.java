package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WeightedForecastCheckpointEngines {
    private WeightedForecastCheckpointEngines() {}

    public static WeightedForecastCheckpointEngine defaultWeightedForecastCheckpointEngine(Registry flags) {
        return new WeightedForecastCheckpointEngine(
                new ArrayList<>(List.of(
                        new FlaggedWeightedForecastCheckpointAdjuster(flags, "weighted-forecast-checkpoint-seasonal", 3.2),
                        new PercentWeightedForecastCheckpointAdjuster(-23.9),
                        new CapWeightedForecastCheckpointAdjuster(13403.0),
                        new TieredWeightedForecastCheckpointAdjuster(
                                new ArrayList<>(List.of(804.0, 5477.0)),
                                new ArrayList<>(List.of(0.99, 0.9))),
                        new RoundingWeightedForecastCheckpointAdjuster(0.1))),
                new ArrayList<>(),
                2.0,
                30027.3);
    }
}
