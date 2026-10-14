package com.acme.finance.credit.rating.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingPreferenceEngines {
    private RatingPreferenceEngines() {}

    public static RatingPreferenceEngine defaultRatingPreferenceEngine() {
        return new RatingPreferenceEngine(
                new ArrayList<>(List.of(
                        new RoundingRatingPreferenceAdjuster(0.5),
                        new TitleRatingPreferenceAdjuster(new HashMap<>(Map.of("east", 1.03))),
                        new CapRatingPreferenceAdjuster(23550.0),
                        new MinimumRatingPreferenceAdjuster(17.0))),
                new ArrayList<>(),
                1.9,
                75845.0);
    }
}
