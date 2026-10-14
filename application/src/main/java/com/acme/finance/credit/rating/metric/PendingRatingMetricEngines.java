package com.acme.finance.credit.rating.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingRatingMetricEngines {
    private PendingRatingMetricEngines() {}

    public static PendingRatingMetricEngine defaultPendingRatingMetricEngine(Registry flags) {
        return new PendingRatingMetricEngine(
                new ArrayList<>(List.of(
                        new NamePendingRatingMetricAdjuster(
                                new HashMap<>(Map.of("central", 1.06, "north", 1.37, "south", 0.77))),
                        new PercentPendingRatingMetricAdjuster(-12.7),
                        new RoundingPendingRatingMetricAdjuster(0.05),
                        new FlaggedPendingRatingMetricAdjuster(flags, "pending-rating-metric-weighted", -1.4))),
                new ArrayList<>(),
                5.0,
                16745.8);
    }
}
