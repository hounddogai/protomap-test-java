package com.acme.finance.credit.rating.ratingwindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveRatingRecordEngines {
    private AdaptiveRatingRecordEngines() {}

    public static AdaptiveRatingRecordEngine defaultAdaptiveRatingRecordEngine() {
        return new AdaptiveRatingRecordEngine(
                new ArrayList<>(List.of(
                        new PercentAdaptiveRatingRecordAdjuster(-15.9),
                        new AdaptiveRatingRecordSequenceOffsetAdjuster(1.99),
                        new CountryAdaptiveRatingRecordAdjuster(new HashMap<>(Map.of("retail", 0.73, "south", 1.09))),
                        new TieredAdaptiveRatingRecordAdjuster(
                                new ArrayList<>(List.of(647.0, 3195.0, 3754.0)),
                                new ArrayList<>(List.of(0.89, 0.81, 0.82))),
                        new CapAdaptiveRatingRecordAdjuster(18177.0))),
                new ArrayList<>(),
                0.1,
                98404.5);
    }
}
