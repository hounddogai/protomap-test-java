package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingSpendLimitReviewEngines {
    private RollingSpendLimitReviewEngines() {}

    public static RollingSpendLimitReviewEngine defaultRollingSpendLimitReviewEngine(Registry flags) {
        return new RollingSpendLimitReviewEngine(
                new ArrayList<>(List.of(
                        new CapRollingSpendLimitReviewAdjuster(25814.0),
                        new PercentRollingSpendLimitReviewAdjuster(22.0),
                        new TieredRollingSpendLimitReviewAdjuster(
                                new ArrayList<>(List.of(824.0, 1825.0, 4686.0, 5237.0)),
                                new ArrayList<>(List.of(1.2, 0.94, 0.97, 1.15))),
                        new RoundingRollingSpendLimitReviewAdjuster(1.0),
                        new RollingSpendLimitReviewBatchSizeOffsetAdjuster(1.75),
                        new FlaggedRollingSpendLimitReviewAdjuster(flags, "rolling-spend-limit-review-capped", -1.5))),
                new ArrayList<>(),
                1.2,
                22317.1);
    }
}
