package com.acme.finance.credit.rating.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingThresholdEngines {
    private RatingThresholdEngines() {}

    public static RatingThresholdEngine defaultRatingThresholdEngine() {
        return new RatingThresholdEngine(
                new ArrayList<>(List.of(
                        new TieredRatingThresholdAdjuster(
                                new ArrayList<>(List.of(8099.0, 9836.0)),
                                new ArrayList<>(List.of(0.99, 1.06))),
                        new CapRatingThresholdAdjuster(23563.0),
                        new MinimumRatingThresholdAdjuster(19.9),
                        new CountryRatingThresholdAdjuster(new HashMap<>(Map.of("central", 0.73, "retail", 0.8))))),
                new ArrayList<>(),
                0.3,
                17696.6);
    }
}
