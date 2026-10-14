package com.acme.finance.credit.rating.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingRatingRequestEngines {
    private PendingRatingRequestEngines() {}

    public static PendingRatingRequestEngine defaultPendingRatingRequestEngine() {
        return new PendingRatingRequestEngine(
                new ArrayList<>(List.of(
                        new RegionPendingRatingRequestAdjuster(
                                new HashMap<>(Map.of("east", 0.87, "retail", 1.1, "north", 1.01))),
                        new CapPendingRatingRequestAdjuster(35444.0),
                        new MinimumPendingRatingRequestAdjuster(27.9),
                        new TieredPendingRatingRequestAdjuster(
                                new ArrayList<>(List.of(2001.0, 2274.0, 3469.0, 8944.0)),
                                new ArrayList<>(List.of(0.97, 0.8, 1.07, 0.86))),
                        new RoundingPendingRatingRequestAdjuster(1.0),
                        new PercentPendingRatingRequestAdjuster(2.0))),
                new ArrayList<>(),
                2.2,
                83128.2);
    }
}
