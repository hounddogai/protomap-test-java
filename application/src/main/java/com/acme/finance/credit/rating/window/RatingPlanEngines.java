package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingPlanEngines {
    private RatingPlanEngines() {}

    public static RatingPlanEngine defaultRatingPlanEngine(Registry flags) {
        return new RatingPlanEngine(
                new ArrayList<>(List.of(
                        new FlaggedRatingPlanAdjuster(flags, "rating-plan-global", -9.3),
                        new RoundingRatingPlanAdjuster(1.0),
                        new TieredRatingPlanAdjuster(
                                new ArrayList<>(List.of(250.0, 3218.0)),
                                new ArrayList<>(List.of(1.06, 1.01))),
                        new CountryRatingPlanAdjuster(new HashMap<>(Map.of("retail", 1.12, "central", 1.34, "east", 0.9))),
                        new PercentRatingPlanAdjuster(-14.3))),
                new ArrayList<>(),
                2.3,
                17234.7);
    }
}
