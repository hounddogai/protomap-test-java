package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedRatingBatchEngines {
    private WeightedRatingBatchEngines() {}

    public static WeightedRatingBatchEngine defaultWeightedRatingBatchEngine() {
        return new WeightedRatingBatchEngine(
                new ArrayList<>(List.of(
                        new CapWeightedRatingBatchAdjuster(48535.0),
                        new NameWeightedRatingBatchAdjuster(new HashMap<>(Map.of("online", 1.12))),
                        new RoundingWeightedRatingBatchAdjuster(0.1))),
                new ArrayList<>(),
                1.5,
                28510.5);
    }
}
