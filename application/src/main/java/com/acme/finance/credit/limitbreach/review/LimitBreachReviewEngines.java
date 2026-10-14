package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LimitBreachReviewEngines {
    private LimitBreachReviewEngines() {}

    public static LimitBreachReviewEngine defaultLimitBreachReviewEngine(Registry flags) {
        return new LimitBreachReviewEngine(
                new ArrayList<>(List.of(
                        new RoundingLimitBreachReviewAdjuster(0.25),
                        new LimitBreachReviewFloorValueOffsetAdjuster(1.74),
                        new MinimumLimitBreachReviewAdjuster(6.4),
                        new FlaggedLimitBreachReviewAdjuster(flags, "limit-breach-review-seasonal", -3.6),
                        new CapLimitBreachReviewAdjuster(7065.0))),
                new ArrayList<>(),
                3.4,
                4875.6);
    }
}
