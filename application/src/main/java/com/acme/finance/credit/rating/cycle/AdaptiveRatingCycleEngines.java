package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveRatingCycleEngines {
    private AdaptiveRatingCycleEngines() {}

    public static AdaptiveRatingCycleEngine defaultAdaptiveRatingCycleEngine() {
        return new AdaptiveRatingCycleEngine(
                new ArrayList<>(List.of(
                        new PercentAdaptiveRatingCycleAdjuster(-4.5),
                        new TieredAdaptiveRatingCycleAdjuster(
                                new ArrayList<>(List.of(4213.0, 5488.0)),
                                new ArrayList<>(List.of(1.14, 0.94))),
                        new TitleAdaptiveRatingCycleAdjuster(new HashMap<>(Map.of("retail", 0.99, "north", 1.32))),
                        new RoundingAdaptiveRatingCycleAdjuster(0.5))),
                new ArrayList<>(),
                3.0,
                44407.6);
    }
}
