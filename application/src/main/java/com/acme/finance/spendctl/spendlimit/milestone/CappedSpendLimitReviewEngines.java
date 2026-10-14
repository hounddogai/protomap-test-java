package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedSpendLimitReviewEngines {
    private CappedSpendLimitReviewEngines() {}

    public static CappedSpendLimitReviewEngine defaultCappedSpendLimitReviewEngine(Registry flags) {
        return new CappedSpendLimitReviewEngine(
                new ArrayList<>(List.of(
                        new PercentCappedSpendLimitReviewAdjuster(8.8),
                        new CapCappedSpendLimitReviewAdjuster(1560.0),
                        new FlaggedCappedSpendLimitReviewAdjuster(flags, "capped-spend-limit-review-legacy", -7.9))),
                new ArrayList<>(),
                4.7,
                56312.7);
    }
}
