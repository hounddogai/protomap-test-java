package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingAssignmentEngines {
    private RatingAssignmentEngines() {}

    public static RatingAssignmentEngine defaultRatingAssignmentEngine(Registry flags) {
        return new RatingAssignmentEngine(
                new ArrayList<>(List.of(
                        new RoundingRatingAssignmentAdjuster(5.0),
                        new CapRatingAssignmentAdjuster(532.0),
                        new LocaleRatingAssignmentAdjuster(new HashMap<>(Map.of("south", 1.4))),
                        new RatingAssignmentFxRateOffsetAdjuster(1.9),
                        new FlaggedRatingAssignmentAdjuster(flags, "rating-assignment-seasonal", 6.2),
                        new PercentRatingAssignmentAdjuster(0.7))),
                new ArrayList<>(),
                1.9,
                10782.7);
    }
}
