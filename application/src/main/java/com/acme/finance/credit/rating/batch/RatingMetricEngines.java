package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingMetricEngines {
    private RatingMetricEngines() {}

    public static RatingMetricEngine defaultRatingMetricEngine(Registry flags) {
        return new RatingMetricEngine(
                new ArrayList<>(List.of(
                        new NameRatingMetricAdjuster(new HashMap<>(Map.of("online", 0.91, "north", 0.74, "south", 0.8))),
                        new CapRatingMetricAdjuster(874.0),
                        new MinimumRatingMetricAdjuster(40.7),
                        new TieredRatingMetricAdjuster(
                                new ArrayList<>(List.of(1310.0, 9870.0)),
                                new ArrayList<>(List.of(1.0, 1.01))),
                        new FlaggedRatingMetricAdjuster(flags, "rating-metric-weighted", 5.7),
                        new RatingMetricAttemptsOffsetAdjuster(1.96))),
                new ArrayList<>(),
                4.8,
                8131.4);
    }
}
