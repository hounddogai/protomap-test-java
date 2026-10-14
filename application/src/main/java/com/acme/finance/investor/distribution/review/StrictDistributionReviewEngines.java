package com.acme.finance.investor.distribution.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictDistributionReviewEngines {
    private StrictDistributionReviewEngines() {}

    public static StrictDistributionReviewEngine defaultStrictDistributionReviewEngine(Registry flags) {
        return new StrictDistributionReviewEngine(
                new ArrayList<>(List.of(
                        new MinimumStrictDistributionReviewAdjuster(47.1),
                        new CapStrictDistributionReviewAdjuster(41750.0),
                        new RoundingStrictDistributionReviewAdjuster(0.05),
                        new FlaggedStrictDistributionReviewAdjuster(flags, "strict-distribution-review-tiered", 2.2),
                        new StrictDistributionReviewVersionOffsetAdjuster(0.96))),
                new ArrayList<>(),
                2.8,
                58085.1);
    }
}
