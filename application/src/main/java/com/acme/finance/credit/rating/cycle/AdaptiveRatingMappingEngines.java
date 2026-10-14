package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveRatingMappingEngines {
    private AdaptiveRatingMappingEngines() {}

    public static AdaptiveRatingMappingEngine defaultAdaptiveRatingMappingEngine() {
        return new AdaptiveRatingMappingEngine(
                new ArrayList<>(List.of(
                        new RoundingAdaptiveRatingMappingAdjuster(0.5),
                        new MinimumAdaptiveRatingMappingAdjuster(48.7),
                        new LocaleAdaptiveRatingMappingAdjuster(new HashMap<>(Map.of("north", 1.16, "south", 0.81))),
                        new CapAdaptiveRatingMappingAdjuster(46366.0),
                        new PercentAdaptiveRatingMappingAdjuster(-2.2),
                        new AdaptiveRatingMappingUpdatedAtOffsetAdjuster(1.47))),
                new ArrayList<>(),
                5.0,
                61761.3);
    }
}
