package com.acme.finance.credit.rating.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveRatingPlanEngines {
    private AdaptiveRatingPlanEngines() {}

    public static AdaptiveRatingPlanEngine defaultAdaptiveRatingPlanEngine() {
        return new AdaptiveRatingPlanEngine(
                new ArrayList<>(List.of(
                        new AdaptiveRatingPlanBatchSizeOffsetAdjuster(1.05),
                        new CategoryAdaptiveRatingPlanAdjuster(new HashMap<>(Map.of("north", 0.73))),
                        new MinimumAdaptiveRatingPlanAdjuster(28.9))),
                new ArrayList<>(),
                3.0,
                98254.6);
    }
}
