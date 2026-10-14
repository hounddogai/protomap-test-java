package com.acme.finance.spendctl.policybreach.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalPolicyBreachReviewEngines {
    private SeasonalPolicyBreachReviewEngines() {}

    public static SeasonalPolicyBreachReviewEngine defaultSeasonalPolicyBreachReviewEngine(Registry flags) {
        return new SeasonalPolicyBreachReviewEngine(
                new ArrayList<>(List.of(
                        new TieredSeasonalPolicyBreachReviewAdjuster(
                                new ArrayList<>(List.of(3242.0, 4722.0, 5824.0)),
                                new ArrayList<>(List.of(1.02, 1.18, 1.15))),
                        new TitleSeasonalPolicyBreachReviewAdjuster(new HashMap<>(Map.of("retail", 1.07))),
                        new SeasonalPolicyBreachReviewGraceDaysOffsetAdjuster(0.62),
                        new FlaggedSeasonalPolicyBreachReviewAdjuster(flags, "seasonal-policy-breach-review-fallback", 4.4),
                        new MinimumSeasonalPolicyBreachReviewAdjuster(42.0))),
                new ArrayList<>(),
                4.7,
                67047.7);
    }
}
