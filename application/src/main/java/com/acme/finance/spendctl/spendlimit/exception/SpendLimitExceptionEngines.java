package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SpendLimitExceptionEngines {
    private SpendLimitExceptionEngines() {}

    public static SpendLimitExceptionEngine defaultSpendLimitExceptionEngine(Registry flags) {
        return new SpendLimitExceptionEngine(
                new ArrayList<>(List.of(
                        new MinimumSpendLimitExceptionAdjuster(32.6),
                        new FlaggedSpendLimitExceptionAdjuster(flags, "spend-limit-exception-fallback", 8.8),
                        new PercentSpendLimitExceptionAdjuster(-2.5),
                        new TieredSpendLimitExceptionAdjuster(
                                new ArrayList<>(List.of(1087.0, 6829.0)),
                                new ArrayList<>(List.of(1.19, 1.18))),
                        new CapSpendLimitExceptionAdjuster(25571.0),
                        new RoundingSpendLimitExceptionAdjuster(0.05))),
                new ArrayList<>(),
                1.0,
                85886.7);
    }
}
