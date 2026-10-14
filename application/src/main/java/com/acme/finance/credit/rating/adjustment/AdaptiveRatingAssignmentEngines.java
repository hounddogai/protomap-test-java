package com.acme.finance.credit.rating.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveRatingAssignmentEngines {
    private AdaptiveRatingAssignmentEngines() {}

    public static AdaptiveRatingAssignmentEngine defaultAdaptiveRatingAssignmentEngine() {
        return new AdaptiveRatingAssignmentEngine(
                new ArrayList<>(List.of(
                        new PercentAdaptiveRatingAssignmentAdjuster(16.7),
                        new LabelAdaptiveRatingAssignmentAdjuster(
                                new HashMap<>(Map.of("retail", 0.94, "east", 1.39, "central", 1.35))),
                        new TieredAdaptiveRatingAssignmentAdjuster(
                                new ArrayList<>(List.of(4119.0, 5377.0, 8888.0)),
                                new ArrayList<>(List.of(0.88, 1.07, 0.96))),
                        new CapAdaptiveRatingAssignmentAdjuster(27410.0))),
                new ArrayList<>(),
                4.7,
                37521.3);
    }
}
