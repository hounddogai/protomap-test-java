package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RatingCycleEngines {
    private RatingCycleEngines() {}

    public static RatingCycleEngine defaultRatingCycleEngine(Registry flags) {
        return new RatingCycleEngine(
                new ArrayList<>(List.of(
                        new FlaggedRatingCycleAdjuster(flags, "rating-cycle-default", -4.5),
                        new MinimumRatingCycleAdjuster(19.6),
                        new RatingCycleTaxRateOffsetAdjuster(1.79))),
                new ArrayList<>(),
                4.8,
                93710.3);
    }
}
