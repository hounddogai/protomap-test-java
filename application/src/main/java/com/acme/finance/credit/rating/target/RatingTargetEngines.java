package com.acme.finance.credit.rating.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingTargetEngines {
    private RatingTargetEngines() {}

    public static RatingTargetEngine defaultRatingTargetEngine(Registry flags) {
        return new RatingTargetEngine(
                new ArrayList<>(List.of(
                        new FlaggedRatingTargetAdjuster(flags, "rating-target-primary", -6.7),
                        new PercentRatingTargetAdjuster(20.0),
                        new CapRatingTargetAdjuster(31987.0),
                        new LabelRatingTargetAdjuster(new HashMap<>(Map.of("north", 0.8, "west", 0.95))),
                        new MinimumRatingTargetAdjuster(43.1),
                        new RoundingRatingTargetAdjuster(0.25))),
                new ArrayList<>(),
                4.9,
                60472.7);
    }
}
