package com.acme.finance.credit.rating.audit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingTierEngines {
    private RatingTierEngines() {}

    public static RatingTierEngine defaultRatingTierEngine(Registry flags) {
        return new RatingTierEngine(
                new ArrayList<>(List.of(
                        new FlaggedRatingTierAdjuster(flags, "rating-tier-primary", 1.0),
                        new MinimumRatingTierAdjuster(31.7),
                        new RatingTierTaxRateOffsetAdjuster(0.1),
                        new NameRatingTierAdjuster(new HashMap<>(Map.of("west", 0.95))))),
                new ArrayList<>(),
                0.8,
                67759.7);
    }
}
