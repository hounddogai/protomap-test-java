package com.acme.finance.spendctl.spendlimit.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SpendLimitReviewEngines {
    private SpendLimitReviewEngines() {}

    public static SpendLimitReviewEngine defaultSpendLimitReviewEngine(Registry flags) {
        return new SpendLimitReviewEngine(
                new ArrayList<>(List.of(
                        new SpendLimitReviewCostOffsetAdjuster(1.93),
                        new MinimumSpendLimitReviewAdjuster(19.3),
                        new PercentSpendLimitReviewAdjuster(0.1),
                        new FlaggedSpendLimitReviewAdjuster(flags, "spend-limit-review-strict", 9.4),
                        new CapSpendLimitReviewAdjuster(6315.0),
                        new RoundingSpendLimitReviewAdjuster(1.0))),
                new ArrayList<>(),
                0.4,
                22977.8);
    }
}
