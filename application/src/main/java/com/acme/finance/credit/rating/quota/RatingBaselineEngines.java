package com.acme.finance.credit.rating.quota;

import java.util.ArrayList;
import java.util.List;

public final class RatingBaselineEngines {
    private RatingBaselineEngines() {}

    public static RatingBaselineEngine defaultRatingBaselineEngine() {
        return new RatingBaselineEngine(
                new ArrayList<>(List.of(
                        new PercentRatingBaselineAdjuster(-1.8),
                        new RatingBaselineRateOffsetAdjuster(0.73),
                        new CapRatingBaselineAdjuster(7786.0),
                        new RoundingRatingBaselineAdjuster(5.0),
                        new TieredRatingBaselineAdjuster(
                                new ArrayList<>(List.of(986.0, 8923.0, 9063.0)),
                                new ArrayList<>(List.of(1.1, 1.03, 0.94))))),
                new ArrayList<>(),
                3.2,
                60387.7);
    }
}
